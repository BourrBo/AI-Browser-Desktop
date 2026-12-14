// FUN_1400354dc @ 1400354dc

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

ulonglong FUN_1400354dc(ulonglong param_1,undefined2 *param_2,ulonglong param_3,longlong param_4,
                       longlong *param_5,undefined8 param_6)

{
  int iVar1;
  ulonglong uVar2;
  undefined1 auStackY_508 [32];
  undefined2 *local_4d8;
  ulonglong local_4d0;
  ulonglong local_4c8;
  undefined1 local_4c0;
  undefined4 local_4bf;
  undefined2 local_4bb;
  undefined1 local_4b9;
  ulonglong local_4b8;
  longlong *local_4b0;
  longlong local_4a8;
  undefined8 local_4a0;
  undefined4 local_498;
  undefined1 local_494;
  undefined8 local_490;
  undefined4 local_488;
  undefined1 local_480;
  undefined2 local_47e;
  undefined4 local_470;
  undefined1 local_46c;
  undefined8 local_68;
  LPVOID pvStack_60;
  undefined2 **local_58;
  undefined4 local_50;
  ulonglong local_48;
  
  local_48 = DAT_140071348 ^ (ulonglong)auStackY_508;
  if ((param_4 == 0) || ((param_3 != 0 && (param_2 == (undefined2 *)0x0)))) {
    *(undefined1 *)(param_5 + 6) = 1;
    *(undefined4 *)((longlong)param_5 + 0x2c) = 0x16;
    FUN_14002cf64((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0,param_5);
    return 0xffffffff;
  }
  local_4bf = 0;
  local_4bb = 0;
  local_4b9 = 0;
  local_4c8 = 0;
  if (((param_1 & 2) != 0) || (local_4c0 = 0, param_2 == (undefined2 *)0x0)) {
    local_4c0 = 1;
  }
  local_4b0 = param_5;
  local_58 = &local_4d8;
  local_498 = 0;
  local_4a0 = param_6;
  local_494 = 0;
  local_490 = 0;
  local_488 = 0;
  local_480 = 0;
  local_47e = 0;
  local_470 = 0;
  local_46c = 0;
  local_68 = 0;
  pvStack_60 = (LPVOID)0x0;
  local_50 = 0;
  local_4d8 = param_2;
  local_4d0 = param_3;
  local_4b8 = param_1;
  local_4a8 = param_4;
  iVar1 = FUN_140037f5c(&local_4b8);
  uVar2 = (ulonglong)iVar1;
  if (param_2 == (undefined2 *)0x0) goto LAB_140035647;
  if ((param_1 & 1) == 0) {
    if ((param_1 & 2) == 0) {
      if (param_3 == 0) goto LAB_14003560a;
      if (local_4c8 == param_3) {
        uVar2 = 0xfffffffe;
LAB_14003568a:
        param_2[param_3 - 1] = 0;
        goto LAB_140035647;
      }
    }
    else {
      if (param_3 == 0) goto LAB_140035647;
      if (iVar1 < 0) {
        *param_2 = 0;
        goto LAB_140035647;
      }
      if (local_4c8 == param_3) goto LAB_14003568a;
    }
LAB_140035642:
    param_2[local_4c8] = 0;
  }
  else {
    if ((param_3 != 0) || (iVar1 == 0)) {
      if (local_4c8 != param_3) goto LAB_140035642;
      if ((iVar1 < 0) || (uVar2 <= param_3)) goto LAB_140035647;
    }
LAB_14003560a:
    uVar2 = 0xffffffff;
  }
LAB_140035647:
  FUN_1400403b4(pvStack_60);
  return uVar2 & 0xffffffff;
}

