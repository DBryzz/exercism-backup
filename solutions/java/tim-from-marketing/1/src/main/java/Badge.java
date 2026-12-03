class Badge {
    public String print(Integer id, String name, String department) {
        if (department == null) {
            if (id == null) {
                return "%s - OWNER".formatted(name);
            }
            return "[%d] - %s - OWNER".formatted(id, name);
        }else if (id == null) {
            return "%s - %s".formatted(name, department.toUpperCase());
        } else
            return "[%d] - %s - %s".formatted(id, name, department.toUpperCase());
    }
}
