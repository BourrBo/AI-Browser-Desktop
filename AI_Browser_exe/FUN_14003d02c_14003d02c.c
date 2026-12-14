// FUN_14003d02c @ 14003d02c

undefined8 FUN_14003d02c(void)

{
  int iVar1;
  undefined8 uVar2;
  char *pcVar3;
  undefined8 *puVar4;
  
  puVar4 = DAT_140073f48;
  if (DAT_140073f48 == (undefined8 *)0x0) {
LAB_14003d055:
    uVar2 = 0xffffffff;
  }
  else {
    for (; (LPCWSTR)*puVar4 != (LPCWSTR)0x0; puVar4 = puVar4 + 1) {
      iVar1 = FUN_140046dc0(0,0,(LPCWSTR)*puVar4,-1,(LPSTR)0x0,0,(LPBOOL)0x0,(LPBOOL)0x0);
      if (iVar1 == 0) goto LAB_14003d055;
      pcVar3 = _calloc_base((longlong)iVar1,1);
      if (pcVar3 == (char *)0x0) {
        pcVar3 = (char *)0x0;
LAB_14003d100:
        FUN_1400403b4(pcVar3);
        goto LAB_14003d055;
      }
      iVar1 = FUN_140046dc0(0,0,(LPCWSTR)*puVar4,-1,pcVar3,iVar1,(LPBOOL)0x0,(LPBOOL)0x0);
      if (iVar1 == 0) goto LAB_14003d100;
      thunk_FUN_1400495e0(pcVar3,0);
      FUN_1400403b4((LPVOID)0x0);
    }
    uVar2 = 0;
  }
  return uVar2;
}

