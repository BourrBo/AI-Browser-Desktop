// _strnicmp @ 14004ed54

/* Library Function - Single Match
    _strnicmp
   
   Library: Visual Studio 2019 Release */

int __cdecl _strnicmp(char *_Str1,char *_Str2,size_t _MaxCount)

{
  int iVar1;
  ulong *puVar2;
  
  if (DAT_140073fa4 != 0) {
    iVar1 = _strnicmp_l(_Str1,_Str2,_MaxCount,(_locale_t)0x0);
    return iVar1;
  }
  if (((_Str1 != (char *)0x0) && (_Str2 != (char *)0x0)) && (_MaxCount < 0x80000000)) {
    iVar1 = FUN_14004ed08((byte *)_Str1,(byte *)_Str2,_MaxCount);
    return iVar1;
  }
  puVar2 = __doserrno();
  *puVar2 = 0x16;
  FUN_14002d030();
  return 0x7fffffff;
}

