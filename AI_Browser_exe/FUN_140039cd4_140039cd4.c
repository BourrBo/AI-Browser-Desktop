// FUN_140039cd4 @ 140039cd4

int FUN_140039cd4(longlong param_1,int param_2)

{
  longlong *plVar1;
  byte *pbVar2;
  byte *pbVar3;
  int iVar4;
  
  plVar1 = *(longlong **)(param_1 + 8);
  if ((char)plVar1[5] == '\0') {
    FUN_140039d50(plVar1);
  }
  pbVar3 = *(byte **)(param_1 + 0x40);
  iVar4 = 0;
  if (0 < param_2) {
    do {
      if (*pbVar3 == 0) {
        return iVar4;
      }
      pbVar2 = pbVar3 + 1;
      if (-1 < *(short *)(*(longlong *)plVar1[3] + (ulonglong)*pbVar3 * 2)) {
        pbVar2 = pbVar3;
      }
      iVar4 = iVar4 + 1;
      pbVar3 = pbVar2 + 1;
    } while (iVar4 < param_2);
  }
  return iVar4;
}

