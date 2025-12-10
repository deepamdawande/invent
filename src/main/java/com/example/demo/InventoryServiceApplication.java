package com.example.demo;

import com.example.demo.controller.InventoryController;
import com.example.demo.model.Inventory;
import com.example.demo.repository.InventoryRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class InventoryServiceApplication {

    private final InventoryRepository inventoryRepository;

    private final InventoryController inventoryController;

    InventoryServiceApplication(InventoryController inventoryController, InventoryRepository inventoryRepository) {
        this.inventoryController = inventoryController;
        this.inventoryRepository = inventoryRepository;
    }

	public static void main(String[] args) {
		SpringApplication.run(InventoryServiceApplication.class, args);}
		
		@Bean
		public CommandLineRunner loadData(InventoryRepository inventoryRepository) {
			return args ->{
				Inventory inventory = new Inventory();
				inventory.setSkuCode("iPhone_13");
				inventory.setQuantity(100);
				
				Inventory inventory1 = new Inventory();
				inventory1.setSkuCode("iPhone_13_red");
				inventory1.setQuantity(0);
				
				inventoryRepository.save(inventory);
				inventoryRepository.save(inventory1);
			};
	}

}
