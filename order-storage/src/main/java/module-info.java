module order.storage {
    requires static lombok;

    exports com.dut.orders.storage.model;
    exports com.dut.orders.storage.exception;
    // Package com.dut.orders.storage.internal is NOT exported (access control).
}
