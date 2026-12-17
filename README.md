@Test
public void closeTwiceIsFine() {
    Cafe cafe = new Cafe();
    cafe.close();
    cafe.close();
    assertTrue(cafe.isClosed());
}

@Test
public void finishOnAnEmptyCafeTakesNoTime() {
    Simulation sim = new Simulation(42, 0);
    assertEquals(0, sim.closeAndFinish());
}

@Test
public void refusedCustomerIsNotAdded() {
    Cafe cafe = new Cafe();
    cafe.join(new TeaCustomer("Сараа"));
    cafe.close();

    assertThrows(IllegalStateException.class, () -> {
        cafe.join(new CoffeeCustomer("Бат"));
    });
    assertEquals(1, cafe.getLineLength());
}
