package ma.enset.billingservice.web;

import ma.enset.billingservice.entities.Bill;
import ma.enset.billingservice.feign.CustomerServiceRestClient;
import ma.enset.billingservice.feign.InventoryServiceRestClient;
import ma.enset.billingservice.model.Customer;
import ma.enset.billingservice.repository.BillRerpository;
import ma.enset.billingservice.repository.ProductItemRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class BillRestController {
    private final BillRerpository billRerpository;
    private final ProductItemRepository productItemRepository;
    private final CustomerServiceRestClient customerServiceRestClient;
    private final InventoryServiceRestClient inventoryServiceRestClient;


    public BillRestController(BillRerpository billRerpository, ProductItemRepository productItemRepository, CustomerServiceRestClient customerServiceRestClient, InventoryServiceRestClient inventoryServiceRestClient) {
        this.billRerpository = billRerpository;
        this.productItemRepository = productItemRepository;
        this.customerServiceRestClient = customerServiceRestClient;
        this.inventoryServiceRestClient = inventoryServiceRestClient;
    }
    @GetMapping("/bills/{id}")
    public Bill getBillById(@PathVariable long id) {
        Bill bill = billRerpository.findById(id).get();
        Customer customer = customerServiceRestClient.findCustomerById(bill.getCustomerId());
        bill.setCustomer(customer);
        bill.getProductItems().forEach(productItem -> productItem.setProduct(inventoryServiceRestClient.getProductById(productItem.getProductId())));
        return bill;


    }
}
