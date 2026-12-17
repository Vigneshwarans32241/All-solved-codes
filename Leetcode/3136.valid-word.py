class Solution:
    def isValid(self, word: str) -> bool:
        if len(word)>=3:
            i = 0
            v = 0
            c = 0
            while(i<len(word)):
                if word[i].isalnum()==False:
                    return False
                    break
                if word[i].isalpha() and word[i].lower() in 'aeiou':
                    v+=1
                if word[i].isalpha() and word[i].lower() not in 'aeiou':
                    c+=1
                i+=1
            if v==0 or c==0:
                return False
            else:
                return True
        else:
            return False