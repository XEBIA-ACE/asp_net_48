using System.Collections.Generic;
using System.Web.Http.Results;
using MicroProjectApplication.Controllers;
using MicroProjectApplication.Data;
using MicroProjectApplication.Models;
using MicroProjectApplication.Repositories;
using MicroProjectApplication.Services;
using Xunit;

namespace MicroProjectApplication.Tests
{
    // [91fb47c4-d345-5354-b7c0-b5844d6a4289-AC3] Products workflow
    public class ProductsControllerTests : TestBase
    {
        private readonly ProductsController _c = new ProductsController(new ProductService(new ProductRepository()));

        [Fact]
        public void AC3_GetAll_ReturnsSeedList()
        {
            var ok = Assert.IsType<OkNegotiatedContentResult<List<Product>>>(_c.GetAll());
            Assert.Equal(new[] { "Pen", "Book", "Bag" }, ok.Content.ConvertAll(p => p.Name));
            Assert.Equal(new[] { 10m, 50m, 500m }, ok.Content.ConvertAll(p => p.Price));
        }

        [Fact]
        public void AC3_GetById_Valid_ReturnsItem()
        {
            var ok = Assert.IsType<OkNegotiatedContentResult<Product>>(_c.GetById(2));
            Assert.Equal("Book", ok.Content.Name);
        }

        [Fact]
        public void AC3_GetById_Missing_ReturnsNotFound()
        {
            Assert.IsType<NotFoundResult>(_c.GetById(99));
        }

        [Fact]
        public void AC3_Create_AssignsNextId()
        {
            var ok = Assert.IsType<OkNegotiatedContentResult<Product>>(_c.Create(new Product { Name = "Ink", Price = 7 }));
            Assert.Equal(4, ok.Content.Id);
            Assert.Equal(4, InMemoryDataStore.Products.Count);
        }

        [Fact]
        public void AC3_Create_Null_ReturnsBadRequest()
        {
            var bad = Assert.IsType<BadRequestErrorMessageResult>(_c.Create(null));
            Assert.Equal("Invalid product.", bad.Message);
        }

        [Fact]
        public void AC3_Update_Existing_ReturnsUpdated()
        {
            var ok = Assert.IsType<OkNegotiatedContentResult<Product>>(_c.Update(1, new Product { Name = "Marker", Price = 12 }));
            Assert.Equal(1, ok.Content.Id);
            Assert.Equal("Marker", ok.Content.Name);
            Assert.Equal(12m, ok.Content.Price);
        }

        [Fact]
        public void AC3_Update_Missing_ReturnsNotFound()
        {
            Assert.IsType<NotFoundResult>(_c.Update(99, new Product { Name = "x", Price = 1 }));
        }

        [Fact]
        public void AC3_Delete_Existing_ReturnsMessage()
        {
            var ok = Assert.IsType<OkNegotiatedContentResult<string>>(_c.Delete(1));
            Assert.Equal("Product deleted successfully.", ok.Content);
            Assert.IsType<NotFoundResult>(_c.GetById(1));
        }

        [Fact]
        public void AC3_Delete_Missing_ReturnsNotFound()
        {
            Assert.IsType<NotFoundResult>(_c.Delete(99));
        }
    }

    // [91fb47c4-d345-5354-b7c0-b5844d6a4289-AC3] Customers workflow
    public class CustomersControllerTests : TestBase
    {
        private readonly CustomersController _c = new CustomersController(new CustomerService(new CustomerRepository()));

        [Fact]
        public void AC3_GetAll_ReturnsSeedList()
        {
            var ok = Assert.IsType<OkNegotiatedContentResult<List<Customer>>>(_c.GetAll());
            Assert.Equal(new[] { "Mark", "Ravi" }, ok.Content.ConvertAll(x => x.Name));
            Assert.Equal(new[] { "Delhi", "Bangalore" }, ok.Content.ConvertAll(x => x.City));
        }

        [Fact]
        public void AC3_GetById_Valid_ReturnsItem()
        {
            var ok = Assert.IsType<OkNegotiatedContentResult<Customer>>(_c.GetById(2));
            Assert.Equal("Ravi", ok.Content.Name);
        }

        [Fact]
        public void AC3_GetById_Missing_ReturnsNotFound()
        {
            Assert.IsType<NotFoundResult>(_c.GetById(99));
        }

        [Fact]
        public void AC3_Create_AssignsNextId()
        {
            var ok = Assert.IsType<OkNegotiatedContentResult<Customer>>(_c.Create(new Customer { Name = "Asha", City = "Pune" }));
            Assert.Equal(3, ok.Content.Id);
        }

        [Fact]
        public void AC3_Create_Null_ReturnsBadRequest()
        {
            var bad = Assert.IsType<BadRequestErrorMessageResult>(_c.Create(null));
            Assert.Equal("Invalid customer.", bad.Message);
        }

        [Fact]
        public void AC3_Update_Existing_ReturnsUpdated()
        {
            var ok = Assert.IsType<OkNegotiatedContentResult<Customer>>(_c.Update(1, new Customer { Name = "Marky", City = "Goa" }));
            Assert.Equal(1, ok.Content.Id);
            Assert.Equal("Marky", ok.Content.Name);
            Assert.Equal("Goa", ok.Content.City);
        }

        [Fact]
        public void AC3_Update_Missing_ReturnsNotFound()
        {
            Assert.IsType<NotFoundResult>(_c.Update(99, new Customer { Name = "x", City = "y" }));
        }

        [Fact]
        public void AC3_Delete_Existing_ReturnsMessage()
        {
            var ok = Assert.IsType<OkNegotiatedContentResult<string>>(_c.Delete(1));
            Assert.Equal("Customer deleted successfully.", ok.Content);
        }

        [Fact]
        public void AC3_Delete_Missing_ReturnsNotFound()
        {
            Assert.IsType<NotFoundResult>(_c.Delete(99));
        }
    }
}
