package ua.cn.stu.service;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;
import ua.cn.stu.domain.Supplier;

import java.util.List;

@WebService
public interface SupplierService {

    @WebMethod
    @WebResult(name = "Supplier")
    List<Supplier> getAllSuppliers();

    @WebMethod
    @WebResult(name = "Supplier")
    Supplier addSupplier(@WebParam(name = "Supplier") Supplier supplier);

    @WebMethod
    @WebResult(name = "Supplier")
    Supplier updateSupplier(@WebParam(name = "Supplier") Supplier supplier);

    @WebMethod
    @WebResult(name = "Supplier")
    void deleteSupplier(@WebParam(name = "Supplier") Long supplierId);

}
