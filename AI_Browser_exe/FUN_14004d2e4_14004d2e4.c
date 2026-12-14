// FUN_14004d2e4 @ 14004d2e4

undefined4 FUN_14004d2e4(ushort *param_1)

{
  int iVar1;
  int iVar2;
  int iVar3;
  int iVar4;
  
  if (param_1 != (ushort *)0x0) {
    iVar3 = 0;
    iVar4 = 0xe3;
    do {
      iVar1 = (iVar4 + iVar3) / 2;
      iVar2 = __ascii_wcsnicmp(param_1,(ushort *)(&PTR_DAT_140063f70)[(longlong)iVar1 * 2],0x55);
      if (iVar2 == 0) {
        iVar3 = *(int *)(&DAT_140063f78 + (longlong)iVar1 * 0x10);
        if (iVar3 < 0) {
          return 0;
        }
        if (0xe3 < (ulonglong)(longlong)iVar3) {
          return 0;
        }
        return *(undefined4 *)(&DAT_140062520 + (longlong)iVar3 * 0x10);
      }
      if (iVar2 < 0) {
        iVar4 = iVar1 + -1;
      }
      else {
        iVar3 = iVar1 + 1;
      }
    } while (iVar3 <= iVar4);
  }
  return 0;
}

