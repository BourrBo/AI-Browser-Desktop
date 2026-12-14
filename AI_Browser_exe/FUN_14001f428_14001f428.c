// FUN_14001f428 @ 14001f428

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

undefined8 * FUN_14001f428(undefined8 *param_1,short *param_2)

{
  undefined1 (*pauVar1) [32];
  ulonglong uVar2;
  longlong *plVar3;
  undefined8 *puVar4;
  short *psVar5;
  undefined1 auStack_198 [32];
  undefined4 local_178;
  undefined8 *local_170;
  undefined8 local_168 [3];
  longlong local_150 [29];
  undefined8 local_68 [8];
  ulonglong local_28;
  
  local_28 = DAT_140071348 ^ (ulonglong)auStack_198;
  local_178 = 1;
  local_170 = param_1;
  if (*(longlong *)(param_2 + 8) == 0) {
    pauVar1 = (undefined1 (*) [32])FUN_14003b5b4((undefined1 (*) [32])0x0,1);
    if (pauVar1 == (undefined1 (*) [32])0x0) {
      plVar3 = FUN_1400034a4(local_150);
      puVar4 = FUN_1400032c0(local_168,
                             "s\\open\\src\\jdk.jpackage\\windows\\native\\common\\WinFileUtils.cpp"
                             ,"FileUtils::toAbsolutePath",0x5b);
      plVar3 = FUN_1400015f4(plVar3,"_tgetcwd() failed");
      FUN_140007140(local_68,(longlong)plVar3,puVar4);
                    /* WARNING: Subroutine does not return */
      _CxxThrowException(local_68,(ThrowInfo *)&DAT_14006f4c0);
    }
    *param_1 = 0;
    param_1[1] = 0;
    param_1[2] = 0;
    param_1[3] = 0;
    uVar2 = FUN_14002d22c(pauVar1);
    FUN_140001934(param_1,(undefined8 *)pauVar1,uVar2);
    local_178 = 1;
    FUN_14002d0c8(pauVar1);
    if (param_1[2] == 0) {
      plVar3 = FUN_1400034a4(local_150);
      puVar4 = FUN_1400032c0(local_168,
                             "s\\open\\src\\jdk.jpackage\\windows\\native\\common\\WinFileUtils.cpp"
                             ,"FileUtils::toAbsolutePath",0x56);
      plVar3 = FUN_1400015f4(plVar3,"_tgetcwd() returned empty string");
      FUN_140007140(local_68,(longlong)plVar3,puVar4);
                    /* WARNING: Subroutine does not return */
      _CxxThrowException(local_68,(ThrowInfo *)&DAT_14006f4c0);
    }
  }
  else {
    psVar5 = param_2;
    if (7 < *(ulonglong *)(param_2 + 0xc)) {
      psVar5 = *(short **)param_2;
    }
    pauVar1 = FUN_14003b310((undefined1 (*) [32])0x0,psVar5,1);
    if (pauVar1 == (undefined1 (*) [32])0x0) {
      plVar3 = FUN_1400034a4(local_150);
      puVar4 = FUN_1400032c0(local_168,
                             "s\\open\\src\\jdk.jpackage\\windows\\native\\common\\WinFileUtils.cpp"
                             ,"FileUtils::toAbsolutePath",0x65);
      plVar3 = FUN_1400015f4(plVar3,"_tfullpath(");
      plVar3 = FUN_140003ec4(plVar3,(undefined8 *)param_2);
      plVar3 = FUN_1400015f4(plVar3,") failed");
      FUN_140007140(local_68,(longlong)plVar3,puVar4);
                    /* WARNING: Subroutine does not return */
      _CxxThrowException(local_68,(ThrowInfo *)&DAT_14006f4c0);
    }
    *param_1 = 0;
    param_1[1] = 0;
    param_1[2] = 0;
    param_1[3] = 0;
    uVar2 = FUN_14002d22c(pauVar1);
    FUN_140001934(param_1,(undefined8 *)pauVar1,uVar2);
    FUN_14002d0c8(pauVar1);
  }
  return param_1;
}

