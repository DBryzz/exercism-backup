
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

class BookStore {
    private static final int unitPrice = 8;

    double calculateBasketCost(List<Integer> inputSeries) {

        if (inputSeries.isEmpty())
            return 0.0;
        
        AtomicInteger s1 = new AtomicInteger();
        AtomicInteger s2 = new AtomicInteger();
        AtomicInteger s3 = new AtomicInteger();
        AtomicInteger s4 = new AtomicInteger();
        AtomicInteger s5 = new AtomicInteger();
        inputSeries.stream().filter(integer -> integer==1).toList().forEach(integer -> s1.getAndIncrement());
        inputSeries.stream().filter(integer -> integer==2).toList().forEach(integer -> s2.getAndIncrement());
        inputSeries.stream().filter(integer -> integer==3).toList().forEach(integer -> s3.getAndIncrement());
        inputSeries.stream().filter(integer -> integer==4).toList().forEach(integer -> s4.getAndIncrement());
        inputSeries.stream().filter(integer -> integer==5).toList().forEach(integer -> s5.getAndIncrement());
            
        List<Integer> series = new ArrayList<>();
        series.addAll(Arrays.asList(s1.intValue(), s2.intValue(), s3.intValue(), s4.intValue(), s5.intValue()));
        series.removeAll(Collections.singleton(0));
        
        List<String> combinationList = new ArrayList<>();
        List<Double> combinationDiscountList = new ArrayList<>();

        List<Integer> initialSeries = series;
        int numberOfItems = 0;
        for (Integer integer1 : series) {
            numberOfItems = numberOfItems + integer1;
        }
        
        int nextNumberGrouped = series.size();
        int numberGrouped = series.size();
        int initialNumberOfSeriesType  = series.size();
        int numberOfSeriesTypeConsidered = series.size();
        double discountValue = 0;
        
        while (numberOfSeriesTypeConsidered >= 1) {
            System.out.println("GROUP BY " + numberGrouped);
            String combination = String.valueOf(numberGrouped);

            while (numberGrouped > 0) {
                List<Integer> tempSeries = new ArrayList<>();

                if (numberGrouped != 1) {
                    series.removeAll(Collections.singleton(0));
                    Collections.sort(series);
                    System.out.println(series);
                    if (nextNumberGrouped == 5 && series.size()>0) {
                        for (int i = series.size()-1; i >= 0; i--) {
                                tempSeries.add(series.get(i) - 1);
                        }
                        System.out.println(tempSeries);
                    }

                    if (nextNumberGrouped == 4 && series.size()>0) {
                        for (int i = series.size()-1; i >= 0; i--) {
                                tempSeries.add(series.get(i) - 1);
                                System.out.println(tempSeries.size());
                        }
                        System.out.println(tempSeries.size());
                        if (series.size()>4) {
                            tempSeries.remove(series.size()-1);
                            tempSeries.add(series.get(0));
                        }
                        System.out.println(tempSeries.size());
                    }

                    if (nextNumberGrouped == 3 && series.size()>0) {
                        for (int i = series.size()-1; i >= 0; i--) {
                                tempSeries.add(series.get(i) - 1);
                                System.out.println(tempSeries.size());
                        }
                        if (series.size()==5) {
                            tempSeries.remove(series.size()-1);
                            tempSeries.remove(series.size()-2);

                            tempSeries.add(series.get(0));
                            tempSeries.add(series.get(1));
                        }
                        if (series.size()==4) {
                            tempSeries.remove(series.size()-1);

                            tempSeries.add(series.get(0));
                        }
                        System.out.println(tempSeries.size());
                    }

                    if (nextNumberGrouped == 2 && series.size()>0) {
                        for (int i = series.size()-1; i >= 0; i--) {
                                tempSeries.add(series.get(i) - 1);
                                System.out.println(tempSeries.size());
                        }
                        if (series.size()==5) {
                            tempSeries.remove(series.size()-1);
                            tempSeries.remove(series.size()-2);
                            tempSeries.remove(series.size()-3);

                            tempSeries.add(series.get(0));
                            tempSeries.add(series.get(1));
                            tempSeries.add(series.get(2));
                        }
                        if (series.size()==4) {
                            tempSeries.remove(series.size()-1);
                            tempSeries.remove(series.size()-2);
                            tempSeries.add(series.get(0));
                            tempSeries.add(series.get(1));
                        }
                        if (series.size()==3) {
                            tempSeries.remove(series.size()-1);

                            tempSeries.add(series.get(0));
                        }
                        System.out.println(tempSeries.size());
                    }

                    tempSeries.removeAll(Collections.singleton(0));

                    System.out.println(numberGrouped);
                    discountValue += calculateDiscountedPrice(numberGrouped);
                    System.out.println(tempSeries.size());
                    System.out.println(discountValue);
                } else if (nextNumberGrouped == 1) {
                    discountValue = numberOfItems * calculateDiscountedPrice(1);
                } else {

                    discountValue += series.get(0) * calculateDiscountedPrice(1);
                }

                series = tempSeries;
                System.out.println(series);
                numberGrouped = numberGrouped > series.size() ? series.size() : nextNumberGrouped > numberGrouped ? numberGrouped : nextNumberGrouped;
                System.out.println(numberGrouped);
                combination += (numberGrouped == 1) ? "-" + numberGrouped + "(" + series.get(0) + ")" : "-" + numberGrouped;


            }
            System.out.println(discountValue);
            combinationList.add(combination);
            combinationDiscountList.add(discountValue);
            discountValue = 0;

            numberOfSeriesTypeConsidered = numberOfSeriesTypeConsidered-1;
            series = initialSeries;

            numberGrouped = numberOfSeriesTypeConsidered;
            nextNumberGrouped = numberOfSeriesTypeConsidered;


        }


        for (double discVal: combinationDiscountList) {
            System.out.println("Discount Combination  " + combinationList.get(combinationDiscountList.indexOf(discVal)) + " : " + discVal );
        }

        List<Double> backupDiscountList = combinationDiscountList;
        Collections.sort(backupDiscountList);
        System.out.println("The best discount combination is: ");
        System.out.println(combinationList.get(combinationDiscountList.indexOf(backupDiscountList.get(0))) + ": " + backupDiscountList.get(0));

           return backupDiscountList.get(0);
    }

    
 public static double calculateDiscountedPrice(int number) {
        double rate;
        switch (number){
            case 2:
                rate = 0.05;
                break;
            case 3:
                rate = 0.1;
                break;
            case 4:
                rate = 0.2;
                break;
            case 5:
                rate = 0.25;
                break;
            default:
                rate = 0;
                break;
    }
    double discount = number*(unitPrice - unitPrice*rate);
        return discount;
    }
}
