package com.invoiceprocessing.server.dao;


import com.invoiceprocessing.server.model.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;

//this interface stores/saves database in mySQL
public interface InvoiceDao extends JpaRepository<Invoice, Long> {

}
