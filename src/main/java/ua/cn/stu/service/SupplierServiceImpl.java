package ua.cn.stu.service;

import jakarta.jws.WebService;
import ua.cn.stu.dao.HibernateDAOFactory;
import ua.cn.stu.domain.Supplier;

import java.util.List;

@WebService(endpointInterface = "ua.cn.stu.service.SupplierService",
            serviceName = "supplierservice")
public class SupplierServiceImpl implements SupplierService {

    @Override
    public List<Supplier> getAllSuppliers() {
        return HibernateDAOFactory.getInstance().getSupplierDAO().getAllSuppliers();
    }

    @Override
    public Supplier addSupplier(Supplier supplier) {
        HibernateDAOFactory.getInstance().getSupplierDAO().createSupplier(supplier);
        return supplier;
    }

    @Override
    public Supplier updateSupplier(Supplier supplier) {
        HibernateDAOFactory.getInstance().getSupplierDAO().updateSupplier(supplier);
        return supplier;
    }

    @Override
    public void deleteSupplier(Long supplierId) {
        HibernateDAOFactory.getInstance().getSupplierDAO().deleteSupplierById(supplierId);
    }
}
