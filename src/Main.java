public class Main {}
public static void main(String[] args) {
    System.out.printf(" Задание 1 ");

    int age = 18;
    if (age >= 18) {
        System.out.println("Если возраст человека равен 18, то он совершеннолетний");
    }
    int age1 = 17;
    if (age1 >= 18) {
        System.out.println("Если возраст человека равен 18, то он совершеннолетний");
    } else {
        System.out.println("Если возраст человека равен 17, то он  еще  не достиг совершеннолетия," +
                " но нужно немного подождать");
    }


    System.out.println(" Задание 2");

    int t = 4;
    if (t >= 5)
        System.out.println("Пора надеть шапку");
    int t2 = 4;
    if (t2 >= 5) ;
    System.out.println("Сегодня тепло, можно идти без шапки — если температура воздуха выше 5 градусов");
    {
        System.out.println(" Задание 3 ");
        int speed = 70;
        if (speed >= 60) ;
        System.out.println(" Если скорость " + speed + " то водителю придётся заплатить штраф ");
        int speed2 = 40;
        if (speed2 < 60) ;
        System.out.println(" Если скорость " + speed2 + " то водителю можно ехать спокойно ");

        System.out.println("Задание 4 ");
        int ageFrom2To6 = 2;
        if (ageFrom2To6 >= 2 && ageFrom2To6 <= 6) ;
        System.out.println(" Если возраст человека равен " + ageFrom2To6 + " то ему нужно ходить в детский сад ");
        int ageFrom7to17 = 7;
        if (ageFrom7to17 >= 7 && ageFrom7to17 <= 17) ;
        System.out.println(" Если возраст человека равен " + ageFrom7to17 + " то ему нужно ходить в школу");
        int ageFrom18to24 = 18;
        if (ageFrom18to24 >= 18 && ageFrom18to24 <= 24) ;
        System.out.println(" Если возраст человека равен " + ageFrom18to24 + " то ему нужно ходить в университет ");
        int ageFromMoreThan = 25;
        if (ageFromMoreThan >= 25 && ageFromMoreThan <= 18) ;
        System.out.println(" Если возраст человека равен " + ageFromMoreThan + " то ему нужно ходить на работу ");

        System.out.println(" Задание 5 ");
        int ageFromLessThan5 = 4;
        System.out.println(" Если возраст ребёнка равен " + ageFromLessThan5 + " то он не может кататься на аттракционе");
        int ageFromM5to14 = 6;
        if (ageFromM5to14 >= 5 && ageFromM5to14 <= 14) ;
        System.out.println(" Если возраст ребёнка равен " + ageFromM5to14 + " то он может кататься на аттракционе только в сопровождении взрослого");
        int ageFromMoreThan14 = 14;
        if (ageFromMoreThan14 >= 15) {
            System.out.println("Если возраст  ребенка равен " + ageFromMoreThan14  +   ", то он может кататься на " +
                    "аттракционе  без  сопровождения взрослого.");
        } else {
            System.out.println("Если меньше 14 лет, то может кататься, но в  сопровождении взрослого ");
        }


        System.out.println("Задание № 6 ");

        int place = 0;
        if (place  >  60) {
            System.out.println("Если место под номером " + place  +   ", то   место стоячее");
        }
        if (place  <= 60 && place != 0) {
            System.out.println("Если место под номером " + place + ", то   место сидячее");
        }   else {
            System.out.println("Если мест " + place +  ", то вагон уже полностью забит ");
        }


        System.out.println("Задание № 7");

        int One = 10;
        int Two = 2;
        int Three = 3;

        if (One>Two && One>Three) {
            System.out.println("Максимальное число равное " + One );
        }
        else if (Two>One && Two>Three) {
            System.out.println("Максимальное число равное " + Three );
        }
        else if  (Three>One && Three>Two) {
            System.out.println("Максимальное число равное " + Three );
        }
РП



    }
}

