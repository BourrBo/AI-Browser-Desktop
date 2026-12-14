// FUN_140003004 @ 140003004

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

longlong * FUN_140003004(longlong *param_1)

{
  LPVOID pvVar1;
  longlong *plVar2;
  longlong *plVar3;
  longlong *plVar4;
  LPVOID pvVar5;
  undefined1 auStack_68 [32];
  longlong *local_48;
  longlong local_40 [4];
  ulonglong local_20;
  
  local_20 = DAT_140071348 ^ (ulonglong)auStack_68;
  *param_1 = 0;
  param_1[1] = 0;
  param_1[2] = 0;
  plVar4 = param_1 + 3;
  *plVar4 = 0;
  param_1[4] = 0;
  param_1[5] = 0;
  param_1[6] = 7;
  *(undefined2 *)plVar4 = 0;
  param_1[7] = 0;
  param_1[8] = 0;
  param_1[9] = 0;
  param_1[10] = 7;
  *(undefined2 *)(param_1 + 7) = 0;
  param_1[0xb] = 0;
  param_1[0xc] = 0;
  param_1[0xd] = 0;
  param_1[0xe] = 7;
  *(undefined2 *)(param_1 + 0xb) = 0;
  param_1[0xf] = 0;
  param_1[0x10] = 0;
  param_1[0x11] = 0;
  param_1[0x12] = 7;
  *(undefined2 *)(param_1 + 0xf) = 0;
  param_1[0x13] = 0;
  param_1[0x14] = 0;
  param_1[0x15] = 0;
  param_1[0x16] = 7;
  *(undefined2 *)(param_1 + 0x13) = 0;
  param_1[0x17] = 0;
  param_1[0x18] = 0;
  param_1[0x19] = 0;
  param_1[0x1a] = 0;
  param_1[0x1b] = 0;
  param_1[0x1c] = 0;
  *(undefined1 *)(param_1 + 0x1d) = 0;
  local_48 = param_1;
  plVar3 = FUN_140023378(local_40);
  if (plVar4 != plVar3) {
    if (7 < (ulonglong)param_1[6]) {
      pvVar1 = (LPVOID)*plVar4;
      pvVar5 = pvVar1;
      if ((0xfff < param_1[6] * 2 + 2U) &&
         (pvVar5 = *(LPVOID *)((longlong)pvVar1 + -8),
         0x1f < (ulonglong)((longlong)pvVar1 + (-8 - (longlong)pvVar5)))) {
                    /* WARNING: Subroutine does not return */
        FUN_14002d050();
      }
      thunk_FUN_14002d0c8(pvVar5);
    }
    param_1[5] = 0;
    param_1[6] = 7;
    *(undefined2 *)plVar4 = 0;
    FUN_140027850(plVar4,plVar3,0x20);
    plVar3[2] = 0;
    plVar3[3] = 7;
    *(undefined2 *)plVar3 = 0;
  }
  FID_conflict__Tidy_deallocate(local_40);
  plVar4 = FUN_140022ae8(local_40,1);
  if (param_1 != plVar4) {
    plVar3 = (longlong *)*param_1;
    if (plVar3 != (longlong *)0x0) {
      plVar2 = (longlong *)param_1[1];
      for (; plVar3 != plVar2; plVar3 = plVar3 + 4) {
        FID_conflict__Tidy_deallocate(plVar3);
      }
      pvVar1 = (LPVOID)*param_1;
      pvVar5 = pvVar1;
      if ((0xfff < (param_1[2] - (longlong)pvVar1 & 0xffffffffffffffe0U)) &&
         (pvVar5 = *(LPVOID *)((longlong)pvVar1 + -8),
         0x1f < (ulonglong)((longlong)pvVar1 + (-8 - (longlong)pvVar5)))) {
                    /* WARNING: Subroutine does not return */
        FUN_14002d050();
      }
      thunk_FUN_14002d0c8(pvVar5);
      *param_1 = 0;
      param_1[1] = 0;
      param_1[2] = 0;
    }
    *param_1 = *plVar4;
    param_1[1] = plVar4[1];
    param_1[2] = plVar4[2];
    *plVar4 = 0;
    plVar4[1] = 0;
    plVar4[2] = 0;
  }
  FUN_140004ccc(local_40);
  param_1[0x1e] = 0;
  return param_1;
}

