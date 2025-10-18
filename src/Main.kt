//function can take the perform the specific type of task
//function arguments have three types default,named and required

//unit returning function (if a function does not return any value then its return type of Unit)
fun unitReturningFunction(name: String?): Unit{
    println("my name is ${name}");
}

//returning function
fun returningFunction(x: Int): Int{
    return x+x
}

//default parameter (parameter value is assigned at function definition)
fun defaultParameterFunction(name: String="Muhammad Saad"){
    println(name);
}

//named parameter (on calling we give argument value by their names)
fun namedParameter(name: String?, age: Int?){
    println(name);
    println(age);
}

//required parameter (argument value must be provide when call the function) and it has not default value.
fun requiredParameter(name: String?,age: Int?){
    println(name);
    println(age);
}

fun main(){
    unitReturningFunction("Muhammad Munir");
    requiredParameter("Muhammad Tanvir",22);
    defaultParameterFunction()
    namedParameter(age=22,name="Muhammad Munir");
    println(returningFunction(2))
}
