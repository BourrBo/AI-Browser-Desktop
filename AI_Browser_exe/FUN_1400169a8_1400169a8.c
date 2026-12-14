// FUN_1400169a8 @ 1400169a8

longlong * FUN_1400169a8(longlong *param_1,undefined8 param_2,longlong param_3)

{
  int iVar1;
  longlong *plVar2;
  bool bVar3;
  longlong lVar4;
  error_code *peVar5;
  char *pcVar6;
  uint uVar7;
  longlong *local_60;
  char local_58;
  undefined4 local_50 [4];
  failure local_40 [40];
  
  FUN_1400036b0(&local_60,param_1);
  if (local_58 == '\0') {
    uVar7 = 4;
  }
  else {
    uVar7 = 0;
    if (0 < param_3) {
      plVar2 = *(longlong **)((longlong)*(int *)(*param_1 + 4) + 0x48 + (longlong)param_1);
      lVar4 = (**(code **)(*plVar2 + 0x48))(plVar2,param_2);
      uVar7 = 0;
      if (lVar4 != param_3) {
        uVar7 = 4;
      }
    }
  }
  iVar1 = *(int *)(*param_1 + 4);
  uVar7 = ~-(uint)(*(longlong *)((longlong)param_1 + (longlong)iVar1 + 0x48) != 0) & 4 |
          uVar7 | *(uint *)((longlong)param_1 + (longlong)iVar1 + 0x10) & 0x17;
  *(uint *)((longlong)param_1 + (longlong)iVar1 + 0x10) = uVar7;
  uVar7 = uVar7 & *(uint *)((longlong)param_1 + (longlong)iVar1 + 0x14);
  if (uVar7 != 0) {
    if ((uVar7 & 4) == 0) {
      pcVar6 = "ios_base::failbit set";
      if ((uVar7 & 2) == 0) {
        pcVar6 = "ios_base::eofbit set";
      }
    }
    else {
      pcVar6 = "ios_base::badbit set";
    }
    peVar5 = (error_code *)FUN_1400071e4(local_50,1);
    std::ios_base::failure::failure(local_40,pcVar6,peVar5);
                    /* WARNING: Subroutine does not return */
    _CxxThrowException(local_40,(ThrowInfo *)&DAT_14006f448);
  }
  bVar3 = __uncaught_exception();
  if (!bVar3) {
    FUN_140004b20(local_60);
  }
  plVar2 = *(longlong **)((longlong)*(int *)(*local_60 + 4) + 0x48 + (longlong)local_60);
  if (plVar2 != (longlong *)0x0) {
    (**(code **)(*plVar2 + 0x10))();
  }
  return param_1;
}

