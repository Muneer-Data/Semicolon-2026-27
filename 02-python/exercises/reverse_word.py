def reverse_word(word):
    reversed_text = ""
    for char in word:
        reversed_text = char + reversed_text
    return reversed_text
