// TranslateName @ 14004c7ec

/* Library Function - Single Match
    TranslateName
   
   Library: Visual Studio 2019 Release */

ulonglong TranslateName(longlong param_1,int param_2,longlong *param_3)

{
  int iVar1;
  int iVar2;
  ulonglong in_RAX;
  undefined4 extraout_var;
  longlong lVar3;
  int iVar4;
  
  iVar4 = 0;
  if (-1 < param_2) {
    do {
      iVar1 = (iVar4 + param_2) / 2;
      iVar2 = _wcsicmp((wchar_t *)*param_3,*(wchar_t **)((longlong)iVar1 * 0x10 + param_1));
      in_RAX = CONCAT44(extraout_var,iVar2);
      if (iVar2 == 0) {
        lVar3 = param_1 + 8 + (longlong)iVar1 * 0x10;
        *param_3 = lVar3;
        return CONCAT71((int7)((ulonglong)lVar3 >> 8),1);
      }
      if (iVar2 < 0) {
        param_2 = iVar1 + -1;
      }
      else {
        iVar4 = iVar1 + 1;
      }
    } while (iVar4 <= param_2);
  }
  return in_RAX & 0xffffffffffffff00;
}

