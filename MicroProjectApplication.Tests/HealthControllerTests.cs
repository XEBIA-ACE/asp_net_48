using System.Web.Http.Results;
using MicroProjectApplication.Controllers;
using Xunit;

namespace MicroProjectApplication.Tests
{
    public class HealthControllerTests : TestBase
    {
        // [91fb47c4-d345-5354-b7c0-b5844d6a4289-AC2]
        [Fact]
        public void AC2_Get_ReturnsOkWithExactMessage()
        {
            var result = new HealthController().Get();
            var ok = Assert.IsType<OkNegotiatedContentResult<string>>(result);
            Assert.Equal("Service is running.", ok.Content);
        }
    }
}
