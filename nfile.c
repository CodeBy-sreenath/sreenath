#include<unistd.h>
#include<stdio.h>
#include<sys/types.h>
#include<sys/stat.h>
#include<fcntl.h>
#include<stdlib.h>
int main(void)
{
    char*path,path1[10];
    struct stat*nfile;
    nfile=(struct stat*)malloc(sizeof(struct stat));
    printf("enter the file whose statics");
    scanf("%s",path1);
    stat(path1,nfile);
    printf("user id %d/n",nfile->st_uid);
    printf("block size %d/n",nfile->st_blksize);
    printf("last access time %d/n",nfile->st_atime);
    printf("last modification time %d/n",nfile->st_atime);
    printf("size is %d/n",nfile->st_size);
    printf("number of links %d\n",nfile->st_nlink);
}