using System.Collections.Generic;
using MicroProjectApplication.Data;
using MicroProjectApplication.Models;
using Xunit;

// InMemoryDataStore is static shared state, so tests must not run in parallel.
[assembly: CollectionBehavior(DisableTestParallelization = true)]

namespace MicroProjectApplication.Tests
{
    /// <summary>Resets the static InMemoryDataStore to its seed data before every test.</summary>
    public abstract class TestBase
    {
        protected TestBase()
        {
            InMemoryDataStore.Products = new List<Product>
            {
                new Product { Id = 1, Name = "Pen", Price = 10 },
                new Product { Id = 2, Name = "Book", Price = 50 },
                new Product { Id = 3, Name = "Bag", Price = 500 }
            };
            InMemoryDataStore.Customers = new List<Customer>
            {
                new Customer { Id = 1, Name = "Mark", City = "Delhi" },
                new Customer { Id = 2, Name = "Ravi", City = "Bangalore" }
            };
            InMemoryDataStore.Orders = new List<Order>
            {
                new Order { Id = 1, CustomerId = 1, ProductId = 2, Quantity = 2 },
                new Order { Id = 2, CustomerId = 2, ProductId = 1, Quantity = 5 }
            };
        }
    }
}
