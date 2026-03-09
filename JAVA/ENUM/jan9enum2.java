package ENUM;

class enumClass
{
    public enum day
    {
     MONDAY , TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
    }
public static void main(String[] args)
{
    day today = day.FRIDAY;     
if(today == day.MONDAY)
{
    System.out.println("it's monday!");
}
if(today == day.TUESDAY)
{
    System.out.println("it's tuesday!");
}
if(today == day.WEDNESDAY)
{
    System.out.println("it's wednesday!");
}
if(today==day.THURSDAY)
{
    System.out.println("its thursday!");
}
if(today==day.FRIDAY)
{
    System.out.println("its friday!");
}
switch (today) {
    case SATURDAY:
    case SUNDAY:
        System.out.println("its weekend!");
        break;
    // default:
    //     System.out.println("no such day!!");
    //     break;
}
}
}