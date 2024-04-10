package com.example.demo.bootstrap;

import com.example.demo.domain.InhousePart;
import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.InhousePartRepository;
import com.example.demo.repositories.OutsourcedPartRepository;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import javax.transaction.Transactional;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 *
 */
@Component
@Transactional
public class BootStrapData implements CommandLineRunner {

    private final PartRepository partRepository;
    private final ProductRepository productRepository;

    private final OutsourcedPartRepository outsourcedPartRepository;

    private final InhousePartRepository inhousePartRepository;

    @Autowired
    public BootStrapData(PartRepository partRepository, ProductRepository productRepository, OutsourcedPartRepository outsourcedPartRepository, InhousePartRepository inhousePartRepository) {
        this.partRepository = partRepository;
        this.productRepository = productRepository;
        this.outsourcedPartRepository = outsourcedPartRepository;
        this.inhousePartRepository = inhousePartRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        if (partRepository.count() == 0 && productRepository.count() == 0) {
            // Add sample parts
            InhousePart cpu = new InhousePart();
            cpu.setName("CPU");
            cpu.setPrice(200.0);
            cpu.setInv(10);
            partRepository.save(cpu);

            InhousePart motherboard = new InhousePart();
            motherboard.setName("Motherboard");
            motherboard.setPrice(150.0);
            motherboard.setInv(15);
            partRepository.save(motherboard);

            InhousePart memory = new InhousePart();
            memory.setName("Memory");
            memory.setPrice(80.0);
            memory.setInv(20);
            partRepository.save(memory);

            OutsourcedPart storage = new OutsourcedPart();
            storage.setName("Storage");
            storage.setPrice(100.0);
            storage.setInv(25);
            partRepository.save(storage);

            OutsourcedPart powerSupply;
            powerSupply = new OutsourcedPart();
            powerSupply.setName("Power Supply");
            powerSupply.setPrice(70.0);
            powerSupply.setInv(12);
            partRepository.save(powerSupply);

            OutsourcedPart keyboard;
            keyboard = new OutsourcedPart();
            keyboard.setName("Keyboard");
            keyboard.setPrice(70.0);
            keyboard.setInv(12);
            partRepository.save(keyboard);

            // Add sample product (Computer)
            Product computer = new Product();
            computer.setName("Computer");
            computer.setPrice(700.0);
            computer.setInv(5);
            Set<Part> computerParts = new HashSet<>();
            computerParts.add(cpu);
            computerParts.add(motherboard);
            computerParts.add(memory);
            computerParts.add(storage);
            computerParts.add(powerSupply);
            computerParts.add(keyboard);
            computer.setParts(computerParts);
            productRepository.save(computer);

            // Add sample product (Computer)
            Product laptop = new Product();
            laptop.setName("Laptop");
            laptop.setPrice(700.0);
            laptop.setInv(5);
            Set<Part> laptopParts = new HashSet<>();
            laptopParts.add(cpu);
            laptopParts.add(motherboard);
            laptopParts.add(memory);
            laptopParts.add(storage);
            laptopParts.add(powerSupply);
            laptopParts.add(keyboard);
            laptop.setParts(laptopParts);
            productRepository.save(laptop);

            // Add sample product (Computer)
            Product macbook = new Product();
            macbook.setName("MacBook");
            macbook.setPrice(700.0);
            macbook.setInv(5);
            Set<Part> macbookParts = new HashSet<>();
            macbookParts.add(cpu);
            macbookParts.add(motherboard);
            macbookParts.add(memory);
            macbookParts.add(storage);
            macbookParts.add(powerSupply);
            macbookParts.add(keyboard);
            macbook.setParts(macbookParts);
            productRepository.save(macbook);

            // Add sample product (Computer)
            Product iMac = new Product();
            iMac.setName("iMac");
            iMac.setPrice(700.0);
            iMac.setInv(5);
            Set<Part> iMacParts = new HashSet<>();
            iMacParts.add(cpu);
            iMacParts.add(motherboard);
            iMacParts.add(memory);
            iMacParts.add(storage);
            iMacParts.add(powerSupply);
            iMacParts.add(keyboard);
            iMac.setParts(iMacParts);
            productRepository.save(iMac);

            // Add sample product (Computer)
            Product allInOne = new Product();
            allInOne.setName("ALL in ONE");
            allInOne.setPrice(700.0);
            allInOne.setInv(5);
            Set<Part> allInOneParts = new HashSet<>();
            allInOneParts.add(cpu);
            allInOneParts.add(motherboard);
            allInOneParts.add(memory);
            allInOneParts.add(storage);
            allInOneParts.add(powerSupply);
            allInOneParts.add(keyboard);
            allInOne.setParts(allInOneParts);
            productRepository.save(allInOne);
        }

        List<InhousePart> inHouseParts = (List<InhousePart>) inhousePartRepository.findAll();
        for (InhousePart part : inHouseParts) {
            System.out.println(part.getName() + " " + part.getPartId());
        }

        List<OutsourcedPart> outSourcedParts = (List<OutsourcedPart>) outsourcedPartRepository.findAll();
        for (OutsourcedPart part : outSourcedParts) {
            System.out.println(part.getName() + " " + part.getCompanyName());
        }

        System.out.println("Started in Bootstrap");
        System.out.println("Number of Products" + productRepository.count());
        System.out.println(productRepository.findAll());
        System.out.println("Number of Parts" + partRepository.count());
        System.out.println(partRepository.findAll());

    }
}
