package tn.issat.sfax;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/calcul")
public class CalculRest {

    private Calculatrice calculatrice = new Calculatrice();

    @Path("/addition")
    @Produces(MediaType.APPLICATION_JSON)
    public Response addition(
            @QueryParam("a") double a,
            @QueryParam("b") double b) {

        Operation operation = new Operation(a, b, "addition");
        try {
            double result = calculatrice.addition(a, b);
            operation.setResult(result);
            operation.setMessage("Addition réussie");
            return Response.ok(operation).build();
        } catch (Exception e) {
            operation.setMessage("Erreur lors de l'addition: " + e.getMessage());
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(operation)
                    .build();
        }
    }

    @Path("/soustraction")
    @Produces(MediaType.APPLICATION_JSON)
    public Response soustraction(
            @QueryParam("a") double a,
            @QueryParam("b") double b) {

        Operation operation = new Operation(a, b, "soustraction");
        try {
            double result = calculatrice.soustraction(a, b);
            operation.setResult(result);
            operation.setMessage("Soustraction réussie");
            return Response.ok(operation).build();
        } catch (Exception e) {
            operation.setMessage("Erreur lors de la soustraction: " + e.getMessage());
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(operation)
                    .build();
        }
    }

    @Path("/multiplication")
    @Produces(MediaType.APPLICATION_JSON)
    public Response multiplication(
            @QueryParam("a") double a,
            @QueryParam("b") double b) {

        Operation operation = new Operation(a, b, "multiplication");
        try {
            double result = calculatrice.multiplication(a, b);
            operation.setResult(result);
            operation.setMessage("Multiplication réussie");
            return Response.ok(operation).build();
        } catch (Exception e) {
            operation.setMessage("Erreur lors de la multiplication: " + e.getMessage());
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(operation)
                    .build();
        }
    }

    @Path("/division")
    @Produces(MediaType.APPLICATION_JSON)
    public Response division(
            @QueryParam("a") double a,
            @QueryParam("b") double b) {

        Operation operation = new Operation(a, b, "division");
        try {
            double result = calculatrice.division(a, b);
            operation.setResult(result);
            operation.setMessage("Division réussie");
            return Response.ok(operation).build();
        } catch (ArithmeticException e) {
            operation.setMessage("Erreur: Division par zéro");
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(operation)
                    .build();
        } catch (Exception e) {
            operation.setMessage("Erreur lors de la division: " + e.getMessage());
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(operation)
                    .build();
        }
    }

    @POST
    @Path("/operation")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response operationPost(Operation operation) {
        try {
            double result;
            String op = operation.getOperation().toLowerCase();

            switch (op) {
                case "addition":
                    result = calculatrice.addition(operation.getOperand1(), operation.getOperand2());
                    break;
                case "soustraction":
                    result = calculatrice.soustraction(operation.getOperand1(), operation.getOperand2());
                    break;
                case "multiplication":
                    result = calculatrice.multiplication(operation.getOperand1(), operation.getOperand2());
                    break;
                case "division":
                    result = calculatrice.division(operation.getOperand1(), operation.getOperand2());
                    break;
                default:
                    operation.setMessage("Opération non supportée: " + operation.getOperation());
                    return Response.status(Response.Status.BAD_REQUEST)
                            .entity(operation)
                            .build();
            }

            operation.setResult(result);
            operation.setMessage("Opération " + op + " réussie");
            return Response.ok(operation).build();

        } catch (ArithmeticException e) {
            operation.setMessage("Erreur: Division par zéro");
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(operation)
                    .build();
        } catch (Exception e) {
            operation.setMessage("Erreur lors de l'opération: " + e.getMessage());
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(operation)
                    .build();
        }
    }
}