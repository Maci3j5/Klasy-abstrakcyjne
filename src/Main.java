void main() {

    Cat cat = new Cat("Puszek", 5, "ginger");
    Dog dog = new Dog("Azor", 7, "Bulterier");

    cat.makeSound();
    dog.makeSound();

    Kalkulator calc = new Kalkulator();
    System.out.println(calc.dodaj(8, 5));
    int suma = calc.dodaj(8, 5);
    System.out.println(suma);

    System.out.println(StaticKalkulator.dodaj(5, 8));


//    Zadanie 1 — Samochody i koszt przejazdu (abstrakcja + static)
//
//    Cel: poćwiczyć klasę abstrakcyjną i metodę statyczną liczącą wynik.
//
//    Polecenie:
//    1.	Utwórz abstrakcyjną klasę Car:
//	•	pola: brand (String), costPerKm (double)
//	•	konstruktor ustawiający pola
//	•	abstrakcyjna metoda String type()
//	•	metoda String description() zwracająca np. "Tesla (ELECTRIC), costPerKm=0.20"
//    2.	Utwórz 2 klasy dziedziczące po Car:
//	•	ElectricCar (zwraca "ELECTRIC" w type())
//	•	GasCar (zwraca "GAS" w type())
//    3.	Utwórz klasę TripCalculator z metodą statyczną:
//	•	static double tripCost(Car car, double km) → zwraca koszt przejazdu km * costPerKm
//    4.	W main:
//	•	utwórz minimum 2 auta (np. Tesla i Audi)
//	•	wypisz description() dla każdego
//	•	policz i wypisz koszt przejazdu dla 100 km (użyj TripCalculator.tripCost(...))
//
//⸻
//
//    Zadanie 2 — Warsztat samochodowy: robocizna + części (abstrakcja + static)
//
//    Cel: abstrakcyjna klasa z metodą abstrakcyjną i statyczna metoda sumująca.
//
//            Polecenie:
//    1.	Utwórz abstrakcyjną klasę Service:
//	•	pola: name (String), laborPrice (int)
//	•	konstruktor ustawiający pola
//	•	abstrakcyjna metoda int partsCost()
//	•	metoda int totalCost() zwracająca laborPrice + partsCost()
//	•	metoda String description() zwracająca np. "Oil change | labor=150 | parts=120 | total=270"
//    2.	Utwórz 2 klasy dziedziczące po Service:
//	•	OilChange (ustaw name + laborPrice w konstruktorze, a partsCost() zwraca np. 120)
//	•	BrakePadsChange (np. labor 200, części 300)
//    3.	Utwórz klasę InvoiceUtils z metodą statyczną:
//	•	static int sumAll(Service[] services) → zwraca sumę totalCost() dla wszystkich usług
//    4.	W main:
//	•	utwórz tablicę Service[] z min. 2 usługami
//	•	wypisz description() dla każdej usługi
//	•	wypisz wynik InvoiceUtils.sumAll(...)
//
//⸻
//
//    Zadanie 3 — Mandaty: różne typy, jedna zasada (abstrakcja + static)
//
//    Cel: poćwiczyć abstrakcyjną metodę + statyczną metodę z regułą biznesową.
//
//    Polecenie:
//    1.	Utwórz abstrakcyjną klasę Ticket:
//	•	pola: driverName (String), amount (int)
//	•	konstruktor ustawiający pola
//	•	abstrakcyjna metoda String reason()
//	•	metoda String info() zwracająca np. "Adrian | Speeding | fine=800"
//    2.	Utwórz 2 klasy dziedziczące po Ticket:
//	•	SpeedingTicket (reason = "Speeding")
//	•	ParkingTicket (reason = "Bad parking")
//    3.	Utwórz klasę TicketRules z metodą statyczną:
//	•	static boolean isHighFine(Ticket t) → zwraca true, jeśli amount >= 500
//    4.	W main:
//	•	utwórz minimum 2 mandaty (jeden wysoki, jeden niski)
//	•	wypisz info() dla każdego
//	•	wypisz też wynik TicketRules.isHighFine(...)

    System.out.println("Zad 1:\n");

    GasCar firstCar = new GasCar("Audi", 0.6);

    ElectricCar secondCar = new ElectricCar("Tesla", 0.3);

    System.out.println(firstCar.description() + "\n");
    System.out.println(secondCar.description() + "\n");

    System.out.println("100km roadtrip in Audi cost " + TripCalculator.tripCost(firstCar, 100) + "zł");
    System.out.println("100km roadtrip in Tesla cost " + TripCalculator.tripCost(secondCar, 100) + "zł - but sorry, it was a joke, you can't take Tesla for big roadtrip like 100km, your averange is too low, sell that shit nyggy and buy Audi.");

    System.out.println("\nZad 2:\n");

    OilChange oilChange = new OilChange("Oil change", 100);

    BrakePadsChange brakePadsChange = new BrakePadsChange("Brake pads change", 150);

    Service[] services = new Service[2];
    services[0] = oilChange;
    services[1] = brakePadsChange;

    System.out.println(oilChange.description());
    System.out.println(brakePadsChange.description());

    System.out.println("\nThe total of invoices is " + InvoiceUtils.sumAll(services));

    System.out.println("\nZad 3:\n");

    SpeedingTicket ticket1 = new SpeedingTicket("Adrian", 1000);

    ParkingTicket ticket2 = new ParkingTicket("Maciej", 400);

    System.out.println(ticket1.info());
    System.out.println(ticket2.info());

    System.out.println();

    System.out.println(TicketRules.isHighFine(ticket1));
    System.out.println(TicketRules.isHighFine(ticket2));



}

