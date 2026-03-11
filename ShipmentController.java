@RestController
@RequestMapping("/shipment")
public class ShipmentController {

    @Autowired
    ShipmentService service;

    @PostMapping("/add")
    public Shipment addShipment(@RequestBody Shipment s) {
        return service.addShipment(s);
    }

    @PutMapping("/update")
    public Shipment updateShipment(@RequestBody Shipment s) {
        return service.updateShipment(s);
    }
}