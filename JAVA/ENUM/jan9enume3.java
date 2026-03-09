package ENUM;

    enum level
    {
        LOW, MID, HIGH
    }
class mainnenumm
{
    public static void main(String[] args) {
        level nn = level.MID;
        switch (nn) {
            case LOW:
                System.out.println("low level");
                break;
                case MID:
                    System.out.println("mid level");
                    break;
                    case HIGH:
                        System.out.println("high level");
                        break;
        
            // default:
            // System.out.println("no level");
            // break;
        }
    }
}
