    package entity;

    import jakarta.persistence.Entity;
    import jakarta.persistence.Id;
    import jakarta.persistence.JoinColumn;
    import jakarta.persistence.ManyToOne;

    @Entity

    public class phone {
        @Id
        private Long id ;
        private String name;
        private String color;
        private double price;
        @ManyToOne
        @JoinColumn(name = "manufacturer_id")
        private manufacturer manufacturer;

         public phone() {
        }

        public phone(Long id, String name, String color, double price, manufacturer manufacturer) {
            this.id = id;
            this.name = name;
            this.color = color;
            this.price = price;
            this.manufacturer = manufacturer;
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getColor() {
            return color;
        }

        public void setColor(String color) {
            this.color = color;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }

        public manufacturer getManufacturer() {
            return manufacturer;
        }

        public void setManufacturer(manufacturer manufacturer) {
            this.manufacturer = manufacturer;
        }

        @Override
        public String toString() {
            return "phone{" +
                    "id=" + id +
                    ", name='" + name + '\'' +
                    ", color='" + color + '\'' +
                    ", price=" + price +
                    ", manufacturer=" + manufacturer +
                    '}';
        }
    }
