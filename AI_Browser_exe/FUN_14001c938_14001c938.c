// FUN_14001c938 @ 14001c938

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void FUN_14001c938(longlong param_1,int param_2,undefined1 (*param_3) [32],undefined4 param_4,
                  undefined1 (*param_5) [32],longlong *param_6)

{
  LPVOID pvVar1;
  ulonglong uVar2;
  undefined8 *puVar3;
  LPVOID pvVar4;
  longlong *plVar5;
  wchar_t *pwVar6;
  undefined1 auStack_158 [32];
  LPVOID local_138;
  undefined8 uStack_130;
  undefined8 local_128;
  ulonglong uStack_120;
  _SYSTEMTIME local_118 [2];
  longlong local_f8 [4];
  undefined2 local_d8;
  undefined6 uStack_d6;
  undefined8 local_c8;
  ulonglong uStack_c0;
  undefined4 local_b8;
  longlong local_b0 [4];
  longlong local_90 [5];
  longlong local_68 [4];
  ulonglong local_48;
  
  local_48 = DAT_140071348 ^ (ulonglong)auStack_158;
  FUN_14001bc80((undefined1 (*) [32])local_118);
  FUN_14001d8a8(local_118);
  local_138 = (LPVOID)0x0;
  uStack_130 = 0;
  local_128 = 0;
  uStack_120 = 0;
  uVar2 = FUN_14002d22c(param_3);
  FUN_140001934(&local_138,(undefined8 *)param_3,uVar2);
  puVar3 = FUN_140018ac4(local_68,(ushort *)&local_138);
  if ((undefined8 *)&local_d8 != puVar3) {
    FID_conflict__Tidy_deallocate((longlong *)&local_d8);
    FUN_140027850((undefined8 *)&local_d8,puVar3,0x20);
    puVar3[2] = 0;
    puVar3[3] = 7;
    *(undefined2 *)puVar3 = 0;
  }
  FID_conflict__Tidy_deallocate(local_68);
  if (7 < uStack_120) {
    pvVar4 = local_138;
    if ((0xfff < uStack_120 * 2 + 2) &&
       (pvVar4 = *(LPVOID *)((longlong)local_138 + -8),
       0x1f < (ulonglong)((longlong)local_138 + (-8 - (longlong)pvVar4)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar4);
  }
  uVar2 = FUN_14002d22c(param_5);
  FID_conflict_assign(local_b0,(undefined8 *)param_5,uVar2);
  if (param_2 == 0) {
    pwVar6 = L"TRACE";
  }
  else if (param_2 == 1) {
    pwVar6 = L"INFO";
  }
  else if (param_2 == 2) {
    pwVar6 = L"WARNING";
  }
  else if (param_2 == 3) {
    pwVar6 = L"ERROR";
  }
  else {
    pwVar6 = L"UNKNOWN";
  }
  uVar2 = FUN_14002d22c((undefined1 (*) [32])pwVar6);
  FID_conflict_assign(local_f8,(undefined8 *)pwVar6,uVar2);
  local_b8 = param_4;
  if (local_90 != param_6) {
    plVar5 = param_6;
    if (7 < (ulonglong)param_6[3]) {
      plVar5 = (longlong *)*param_6;
    }
    FID_conflict_assign(local_90,plVar5,param_6[2]);
  }
  (**(code **)(**(longlong **)(param_1 + 8) + 8))(*(longlong **)(param_1 + 8),local_118);
  FID_conflict__Tidy_deallocate(local_90);
  FID_conflict__Tidy_deallocate(local_b0);
  if (7 < uStack_c0) {
    pvVar1 = (LPVOID)CONCAT62(uStack_d6,local_d8);
    pvVar4 = pvVar1;
    if ((0xfff < uStack_c0 * 2 + 2) &&
       (pvVar4 = *(LPVOID *)((longlong)pvVar1 + -8),
       0x1f < (ulonglong)((longlong)pvVar1 + (-8 - (longlong)pvVar4)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar4);
  }
  local_c8 = _DAT_140055c10;
  uStack_c0 = _UNK_140055c18;
  local_d8 = 0;
  FID_conflict__Tidy_deallocate(local_f8);
  return;
}

