[ApiController]
[Route("api/[controller]")]
public class TemperaturaController : ControllerBase
{
    [HttpGet("celsius-para-fahrenheit")]
    public IActionResult CelsiusParaFahrenheit([FromQuery] double valor)
    {
        try
        {
            double resultado = (valor * 9 / 5) + 32;
            return Ok(new { resultado });
        }
        catch (Exception e)
        {
            return StatusCode(500, new { erro = e.Message });
        }
    }

    [HttpGet("fahrenheit-para-celsius")]
    public IActionResult FahrenheitParaCelsius([FromQuery] double valor)
    {
        try
        {
            double resultado = (valor - 32) * 5 / 9;
            return Ok(new { resultado });
        }
        catch (Exception e)
        {
            return StatusCode(500, new { erro = e.Message });
        }
    }
}