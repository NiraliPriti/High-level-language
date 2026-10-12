class java8 {
    public static void main(String[] args) {
        System.out.println("Current Local Date: " + java.time.LocalDate.now());
        //used localtime api to get the time
        System.out.println("Current Local Date and Time: " + java.time.LocalTime.now());
        //used local date time api to get both date and time
        System.out.println("Current Local date and time: " + java.time.LocalDateTime.now());
    }
}