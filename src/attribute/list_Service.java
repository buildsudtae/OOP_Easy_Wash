package attribute;

import java.io.Serializable;
import java.util.ArrayList;

public class list_Service implements Serializable {

    private ArrayList list_service;

    public list_Service() {
        list_service = new ArrayList<Service>();
    }

    public void AddService(Service service) {
        list_service.add(service);
    }

    public int getNumItem() {
        return list_service.size();
    }

    public Service getInfoService(int index) {
        if (index >= 0 && index < list_service.size()) {
            return (Service) list_service.get(index);
        }
        return null;
    }

    public void updateService(int index, Service service) {
        if (index >= 0) {
            list_service.set(index, service);
        }
    }

    public void DeleteService(Service i) {
        list_service.remove(i);
    }

    public ArrayList<Service> getService() {
        return list_service;
    }

    public ArrayList<Service> getAllServices() {
        return new ArrayList<>(list_service);
    }
}
