def findBiggest(arr):
    value = arr[0]

    for a in arr:
        if a > value:
            value = a

    return value