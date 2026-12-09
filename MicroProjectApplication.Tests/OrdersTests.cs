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
    // [91fb47c4-d345-5354-b7c0-b5844d6a4289-AC4] Orders via controller
    public class OrdersControllerTests : TestBase
    {
        private readonly OrdersController _c = new OrdersController(
            new OrderService(new OrderRepository(), new CustomerRepository(), new ProductRepository()));

        private const string BadMessage = "Invalid order. Check CustomerId, ProductId, and Quantity.";

        [Fact]
        public void AC4_GetAll_ReturnsSeedList()
        {
            var ok = Assert.IsType<OkNegotiatedContentResult<List<Order>>>(_c.GetAll());
            Assert.Equal(2, ok.Content.Count);
        }

        [Fact]
        public void AC4_GetById_Valid_ReturnsItem()
        {
            var ok = Assert.IsType<OkNegotiatedContentResult<Order>>(_c.GetById(1));
            Assert.Equal(1, ok.Content.CustomerId);
            Assert.Equal(2, ok.Content.ProductId);
            Assert.Equal(2, ok.Content.Quantity);
        }

        [Fact]
        public void AC4_GetById_Missing_ReturnsNotFound()
        {
            Assert.IsType<NotFoundResult>(_c.GetById(99));
        }

        [Fact]
        public void AC4_Create_Valid_ReturnsOkWithNewId()
        {
            var ok = Assert.IsType<OkNegotiatedContentResult<Order>>(
                _c.Create(new Order { CustomerId = 1, ProductId = 1, Quantity = 3 }));
            Assert.Equal(3, ok.Content.Id);
            Assert.Equal(3, InMemoryDataStore.Orders.Count);
        }

        [Fact]
        public void AC4_Create_InvalidProduct_ReturnsBadRequest()
        {
            var bad = Assert.IsType<BadRequestErrorMessageResult>(
                _c.Create(new Order { CustomerId = 1, ProductId = 99, Quantity = 1 }));
            Assert.Equal(BadMessage, bad.Message);
        }

        [Fact]
        public void AC4_Create_InvalidCustomer_ReturnsBadRequest()
        {
            var bad = Assert.IsType<BadRequestErrorMessageResult>(
                _c.Create(new Order { CustomerId = 99, ProductId = 1, Quantity = 1 }));
            Assert.Equal(BadMessage, bad.Message);
        }

        [Theory]
        [InlineData(0)]
        [InlineData(-1)]
        public void AC4_Create_NonPositiveQuantity_ReturnsBadRequest(int qty)
        {
            var bad = Assert.IsType<BadRequestErrorMessageResult>(
                _c.Create(new Order { CustomerId = 1, ProductId = 1, Quantity = qty }));
            Assert.Equal(BadMessage, bad.Message);
        }

        [Fact]
        public void AC4_Create_Null_ReturnsBadRequest()
        {
            Assert.IsType<BadRequestErrorMessageResult>(_c.Create(null));
        }

        [Fact]
        public void AC4_Delete_Existing_ReturnsMessage()
        {
            var ok = Assert.IsType<OkNegotiatedContentResult<string>>(_c.Delete(1));
            Assert.Equal("Order deleted successfully.", ok.Content);
        }

        [Fact]
        public void AC4_Delete_Missing_ReturnsNotFound()
        {
            Assert.IsType<NotFoundResult>(_c.Delete(99));
        }
    }

    // [91fb47c4-d345-5354-b7c0-b5844d6a4289-AC5] OrderService directly
    public class OrderServiceTests : TestBase
    {
        private readonly OrderService _s = new OrderService(
            new OrderRepository(), new CustomerRepository(), new ProductRepository());

        [Fact]
        public void AC5_Create_Valid_ReturnsOrderAndPersists()
        {
            var created = _s.Create(new Order { CustomerId = 2, ProductId = 3, Quantity = 1 });
            Assert.NotNull(created);
            Assert.Equal(3, created.Id);
            Assert.Same(created, _s.GetById(3));
        }

        [Fact]
        public void AC5_Create_Null_ReturnsNull()
        {
            Assert.Null(_s.Create(null));
        }

        [Fact]
        public void AC5_Create_InvalidCustomer_ReturnsNullAndDoesNotPersist()
        {
            Assert.Null(_s.Create(new Order { CustomerId = 99, ProductId = 1, Quantity = 1 }));
            Assert.Equal(2, _s.GetAll().Count);
        }

        [Fact]
        public void AC5_Create_InvalidProduct_ReturnsNullAndDoesNotPersist()
        {
            Assert.Null(_s.Create(new Order { CustomerId = 1, ProductId = 99, Quantity = 1 }));
            Assert.Equal(2, _s.GetAll().Count);
        }

        [Theory]
        [InlineData(0)]
        [InlineData(-5)]
        public void AC5_Create_NonPositiveQuantity_ReturnsNull(int qty)
        {
            Assert.Null(_s.Create(new Order { CustomerId = 1, ProductId = 1, Quantity = qty }));
            Assert.Equal(2, _s.GetAll().Count);
        }

        [Fact]
        public void AC5_Delete_ReturnsTrueThenFalse()
        {
            Assert.True(_s.Delete(1));
            Assert.False(_s.Delete(1));
        }
    }
}
