// FUN_140023ba8 @ 140023ba8

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 FUN_140023ba8(undefined8 param_1,undefined *param_2,undefined **param_3)

{
  char cVar1;
  undefined *puVar2;
  ulonglong uVar3;
  int *piVar4;
  undefined *puVar5;
  undefined8 **ppuVar6;
  LPVOID pvVar7;
  undefined1 auStackY_228 [32];
  undefined8 *local_1e0 [33];
  undefined8 **local_d8;
  undefined **ppuStack_d0;
  undefined8 local_c8;
  ulonglong uStack_c0;
  LPVOID local_b8;
  undefined8 uStack_b0;
  undefined8 local_a8;
  ulonglong uStack_a0;
  longlong local_98 [16];
  ulonglong local_18;
  
  local_18 = DAT_140071348 ^ (ulonglong)auStackY_228;
  cVar1 = FUN_1400239a8();
  if (cVar1 == '\0') {
    _DAT_140072d70 = NopLogAppender::vftable;
    puVar2 = FUN_14001c8bc();
    puVar5 = &DAT_140072d70;
  }
  else {
    _DAT_140072d78 = _anon_52E8504F::StandardLogAppender::vftable;
    puVar2 = FUN_14001c8bc();
    puVar5 = &DAT_140072d78;
  }
  *(undefined **)(puVar2 + 8) = puVar5;
  local_d8 = (undefined8 **)0x0;
  ppuStack_d0 = (undefined **)0x0;
  local_c8 = 0;
  uStack_c0 = 0;
  uVar3 = FUN_14002d22c((undefined1 (*) [32])L"app::launch");
  FUN_140001934(&local_d8,(undefined8 *)L"app::launch",uVar3);
  piVar4 = (int *)FUN_14001c8bc();
  FUN_14001bf5c(local_98,piVar4,0,
                (undefined1 (*) [32])L"s\\open\\src\\jdk.jpackage\\share\\native\\common\\app.cpp",
                0x80,(undefined1 (*) [32])L"app::launch",&local_d8);
  if (7 < uStack_c0) {
    ppuVar6 = local_d8;
    if ((0xfff < uStack_c0 * 2 + 2) &&
       (ppuVar6 = (undefined8 **)local_d8[-1],
       0x1f < (ulonglong)((longlong)local_d8 + (-8 - (longlong)ppuVar6)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(ppuVar6);
  }
  ppuStack_d0 = &PTR_vftable_1400712c8;
  if (param_3 != (undefined **)0x0) {
    ppuStack_d0 = param_3;
  }
  local_1e0[0] = (undefined8 *)0x0;
  uStack_b0 = 0;
  local_a8 = _DAT_140056300;
  uStack_a0 = _UNK_140056308;
  local_b8 = (LPVOID)0x0;
  local_d8 = local_1e0;
  (*(code *)param_2)();
  FUN_1400236d4(&local_d8);
  FUN_1400236c0();
  if (0xf < uStack_a0) {
    pvVar7 = local_b8;
    if ((0xfff < uStack_a0 + 1) &&
       (pvVar7 = *(LPVOID *)((longlong)local_b8 + -8),
       0x1f < (ulonglong)((longlong)local_b8 + (-8 - (longlong)pvVar7)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar7);
  }
  local_a8 = _DAT_140056300;
  uStack_a0 = _UNK_140056308;
  local_b8 = (LPVOID)((ulonglong)local_b8 & 0xffffffffffffff00);
  if (local_1e0[0] != (undefined8 *)0x0) {
    (**(code **)*local_1e0[0])(local_1e0[0],1);
  }
  FUN_14001c138(local_98);
  return 0;
}

