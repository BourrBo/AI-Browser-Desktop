// FUN_140017b30 @ 140017b30

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

void FUN_140017b30(longlong *param_1)

{
  ulonglong uVar1;
  ulonglong uVar2;
  longlong lVar3;
  longlong *plVar4;
  ulonglong uVar5;
  undefined1 auStackY_98 [32];
  undefined2 local_58 [4];
  longlong local_50 [4];
  longlong local_30 [4];
  ulonglong local_10;
  
  local_10 = DAT_140071348 ^ (ulonglong)auStackY_98;
  uVar2 = param_1[2];
  if (uVar2 != 0) {
    plVar4 = param_1;
    if (7 < (ulonglong)param_1[3]) {
      plVar4 = (longlong *)*param_1;
    }
    if ((short)*plVar4 == 0x22) {
      plVar4 = param_1;
      if (7 < (ulonglong)param_1[3]) {
        plVar4 = (longlong *)*param_1;
      }
      if ((*(short *)((longlong)plVar4 + uVar2 * 2 + -2) == 0x22) && (1 < uVar2)) {
        return;
      }
    }
    uVar2 = FUN_14002d22c((undefined1 (*) [32])&DAT_140056528);
    plVar4 = param_1;
    if (7 < (ulonglong)param_1[3]) {
      plVar4 = (longlong *)*param_1;
    }
    uVar1 = param_1[2];
    uVar5 = uVar1;
    lVar3 = FUN_1400170c4((longlong)plVar4,uVar1,0,(ushort *)&DAT_140056528,uVar2);
    if (lVar3 != -1) {
      local_58[0] = 0x22;
      if (uVar1 == 0x7ffffffffffffffe) {
                    /* WARNING: Subroutine does not return */
        FUN_140004dbc();
      }
      plVar4 = param_1;
      if (7 < (ulonglong)param_1[3]) {
        plVar4 = (longlong *)*param_1;
      }
      FUN_140017318(local_50,CONCAT71((int7)(uVar5 >> 8),0x22),param_1,(undefined8 *)local_58,1,
                    plVar4,uVar1);
      plVar4 = FUN_140001680(local_30,local_50,0x22);
      if (param_1 != plVar4) {
        FID_conflict__Tidy_deallocate(param_1);
        FUN_140027850(param_1,plVar4,0x20);
        plVar4[2] = 0;
        plVar4[3] = 7;
        *(undefined2 *)plVar4 = 0;
      }
      FID_conflict__Tidy_deallocate(local_30);
      FID_conflict__Tidy_deallocate(local_50);
    }
  }
  return;
}

