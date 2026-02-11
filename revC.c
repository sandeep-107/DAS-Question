#include <stdio.h>
#include <string.h>
#include <ctype.h>

char keywords[32][10] = {
    "auto","break","case","char","const","continue","default","do",
    "double","else","enum","extern","float","for","goto","if",
    "int","long","register","return","short","signed","sizeof","static",
    "struct","switch","typedef","union","unsigned","void","volatile","while"
};

int isKeyword(char str[]) {
    for (int i = 0; i < 32; i++) {
        if (strcmp(str, keywords[i]) == 0)
            return 1;
    }
    return 0;
}

// Helper function: remove punctuation from a word
void removePunct(char str[]) {
    int i, j=0;
    char temp[50];
    for(i=0; str[i]!='\0'; i++) {
        if(isalnum(str[i]) || str[i]=='_') {  // letters, digits, underscore
            temp[j++] = str[i];
        }
    }
    temp[j] = '\0';
    strcpy(str, temp);
}

int main() {
    char filename[50];
    printf("Enter file name: ");
    scanf("%s", filename);

    FILE *fp = fopen(filename, "r");
    if(fp == NULL) {
        printf("File not found!\n");
        return 1;
    }

    char word[50];
    int count = 0;

    while(fscanf(fp, "%s", word) != EOF) {
        removePunct(word);           // punctuation remove
        if(isKeyword(word)) {
            count++;
        }
    }

    fclose(fp);
    printf("Total keywords in file: %d\n", count);

    return 0;
}

