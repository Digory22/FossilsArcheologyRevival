package fossilsarcheology.server.fabric;

public interface FieldedDataBlockEntity {
    int getField(int id);
    void setField(int id, int value);
    int getFieldCount();
}
