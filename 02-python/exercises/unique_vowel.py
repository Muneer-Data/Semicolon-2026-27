def count_unique_vowels(word):
    vowels = "aeiou"
    found_vowels = ""
    for char in word.lower():
        if char in vowels and char not in found_vowels:
            found_vowels += char
    return len(found_vowels)
