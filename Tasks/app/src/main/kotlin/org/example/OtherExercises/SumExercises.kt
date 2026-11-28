fun sumOfAnArray(arr: IntArray): IntArray{
    var sum = 0
    for(i in arr){ 
        sum += i
    }
    return arr + sum
}

fun rowSums(arr: Array<IntArray>): Array<IntArray>{
    var sum = 0
    for(i in 0 until arr.size){
        for(j in 0 until arr[i].size){
            sum += arr[i][j]
        }
    }
    return arr
}