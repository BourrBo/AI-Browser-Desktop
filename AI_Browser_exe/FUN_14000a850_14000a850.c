// FUN_14000a850 @ 14000a850

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

bool FUN_14000a850(longlong *param_1)

{
  int iVar1;
  ulonglong uVar2;
  ulonglong uVar3;
  undefined1 auStack_68 [32];
  longlong *local_48;
  longlong local_38;
  undefined1 local_30 [32];
  ulonglong local_10;
  
  local_10 = DAT_140071348 ^ (ulonglong)auStack_68;
  if ((param_1[0xd] == 0) || (*(char *)((longlong)param_1 + 0x71) == '\0')) {
    return true;
  }
  iVar1 = (**(code **)(*param_1 + 0x18))(param_1,0xffffffff);
  if (iVar1 != -1) {
    local_48 = &local_38;
    iVar1 = (**(code **)(*(longlong *)param_1[0xd] + 0x40))
                      ((longlong *)param_1[0xd],(longlong)param_1 + 0x74,local_30,&local_10);
    if (iVar1 == 0) {
      *(undefined1 *)((longlong)param_1 + 0x71) = 0;
    }
    else if (iVar1 != 1) {
      if (iVar1 != 3) {
        return false;
      }
      *(undefined1 *)((longlong)param_1 + 0x71) = 0;
      return true;
    }
    uVar3 = local_38 - (longlong)local_30;
    if ((uVar3 == 0) || (uVar2 = FUN_140034e70(local_30,1,uVar3,param_1[0x10]), uVar3 == uVar2)) {
      return *(char *)((longlong)param_1 + 0x71) == '\0';
    }
  }
  return false;
}

