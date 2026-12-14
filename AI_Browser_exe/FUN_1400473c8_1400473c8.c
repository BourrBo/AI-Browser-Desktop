// FUN_1400473c8 @ 1400473c8

undefined4
FUN_1400473c8(ulonglong *param_1,byte *param_2,ulonglong param_3,LPCWSTR param_4,ulonglong param_5,
             longlong *param_6)

{
  ulonglong uVar1;
  undefined4 uVar2;
  
  uVar2 = 0;
  if (param_2 == (byte *)0x0) {
    if (param_3 != 0) goto LAB_14004742b;
  }
  else {
    if (param_3 == 0) {
LAB_14004742b:
      uVar2 = 0x16;
      *(undefined1 *)(param_6 + 6) = 1;
      *(undefined4 *)((longlong)param_6 + 0x2c) = 0x16;
      goto LAB_140047441;
    }
    *param_2 = 0;
  }
  if (param_1 != (ulonglong *)0x0) {
    *param_1 = 0;
  }
  uVar1 = param_5;
  if (param_3 < param_5) {
    uVar1 = param_3;
  }
  if (0x7fffffff < uVar1) {
    uVar2 = 0x16;
LAB_14004749c:
    *(undefined4 *)((longlong)param_6 + 0x2c) = uVar2;
    *(undefined1 *)(param_6 + 6) = 1;
LAB_140047441:
    FUN_14002cf64((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0,param_6);
    return uVar2;
  }
  uVar1 = FUN_1400474dc(param_2,param_4,uVar1,param_6);
  if (uVar1 == 0xffffffffffffffff) {
    if (param_2 != (byte *)0x0) {
      *param_2 = 0;
    }
    if ((char)param_6[6] == '\0') {
      return 0;
    }
    return *(undefined4 *)((longlong)param_6 + 0x2c);
  }
  uVar1 = uVar1 + 1;
  if (param_2 == (byte *)0x0) goto LAB_1400474b7;
  uVar2 = 0;
  if (param_3 < uVar1) {
    if (param_5 != 0xffffffffffffffff) {
      *param_2 = 0;
      uVar2 = 0x22;
      goto LAB_14004749c;
    }
    uVar2 = 0x50;
    uVar1 = param_3;
  }
  param_2[uVar1 - 1] = 0;
LAB_1400474b7:
  if (param_1 == (ulonglong *)0x0) {
    return uVar2;
  }
  *param_1 = uVar1;
  return uVar2;
}

