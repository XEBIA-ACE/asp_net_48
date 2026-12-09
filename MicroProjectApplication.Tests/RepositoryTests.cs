using MicroProjectApplication.Data;
using MicroProjectApplication.Models;
using MicroProjectApplication.Repositories;
using Xunit;

namespace MicroProjectApplication.Tests
{
    // [91fb47c4-d345-5354-b7c0-b5844d6a4289-AC6]
    public class RepositoryTests : TestBase
    {
        [Fact]
        public void AC6_Products_SeedCountAndLookup()
        {
            var r = new ProductRepository();
            Assert.Equal(3, r.GetAll().Count);
            Assert.Equal("Bag", r.GetById(3).Name);
            Assert.Null(r.GetById(99));
            Assert.Equal(4, InMemoryDataStore.GetNextProductId());
        }

        [Fact]
        public void AC6_Customers_SeedCountAndLookup()
        {
            var r = new CustomerRepository();
            Assert.Equal(2, r.GetAll().Count);
            Assert.Equal("Ravi", r.GetById(2).Name);
            Assert.Null(r.GetById(99));
            Assert.Equal(3, InMemoryDataStore.GetNextCustomerId());
        }

        [Fact]
        public void AC6_Orders_SeedCountAndLookup()
        {
            var r = new OrderRepository();
            Assert.Equal(2, r.GetAll().Count);
            Assert.Equal(5, r.GetById(2).Quantity);
            Assert.Null(r.GetById(99));
            Assert.Equal(3, InMemoryDataStore.GetNextOrderId());
        }

        [Fact]
        public void AC6_NotFound_UpdateAndDelete()
        {
            Assert.Null(new ProductRepository().Update(99, new Product()));
            Assert.False(new ProductRepository().Delete(99));
            Assert.Null(new CustomerRepository().Update(99, new Customer()));
            Assert.False(new CustomerRepository().Delete(99));
            Assert.False(new OrderRepository().Delete(99));
        }

        [Fact]
        public void AC6_NextId_IsOneWhenEmpty()
        {
            InMemoryDataStore.Products.Clear();
            InMemoryDataStore.Customers.Clear();
            InMemoryDataStore.Orders.Clear();
            Assert.Equal(1, InMemoryDataStore.GetNextProductId());
            Assert.Equal(1, InMemoryDataStore.GetNextCustomerId());
            Assert.Equal(1, InMemoryDataStore.GetNextOrderId());
        }
    }
}
