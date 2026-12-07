def est_palindrome_1(mot):
    return mot == mot[::-1]

print(est_palindrome_1("radar"))  
print(est_palindrome_1("hello"))  
