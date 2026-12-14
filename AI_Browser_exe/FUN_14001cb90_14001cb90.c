// FUN_14001cb90 @ 14001cb90

longlong * FUN_14001cb90(longlong *param_1,byte param_2)

{
  byte *pbVar1;
  longlong *plVar2;
  bool bVar3;
  error_code *peVar4;
  int iVar5;
  char *pcVar6;
  uint uVar7;
  uint uVar8;
  longlong *local_58;
  char local_50;
  undefined4 local_48 [4];
  failure local_38 [48];
  
  FUN_1400036b0(&local_58,param_1);
  if (local_50 == '\0') {
    uVar7 = 4;
  }
  else {
    plVar2 = *(longlong **)((longlong)*(int *)(*param_1 + 4) + 0x48 + (longlong)param_1);
    if (*(longlong *)plVar2[8] == 0) {
      iVar5 = 0;
    }
    else {
      iVar5 = *(int *)plVar2[0xb];
    }
    uVar8 = (uint)param_2;
    if (iVar5 < 1) {
      uVar8 = (**(code **)(*plVar2 + 0x18))(plVar2,uVar8);
    }
    else {
      *(int *)plVar2[0xb] = *(int *)plVar2[0xb] + -1;
      pbVar1 = *(byte **)plVar2[8];
      *(byte **)plVar2[8] = pbVar1 + 1;
      *pbVar1 = param_2;
    }
    uVar7 = 0;
    if (uVar8 == 0xffffffff) {
      uVar7 = 4;
    }
  }
  iVar5 = *(int *)(*param_1 + 4);
  uVar8 = ~-(uint)(*(longlong *)((longlong)param_1 + (longlong)iVar5 + 0x48) != 0) & 4 |
          uVar7 | *(uint *)((longlong)param_1 + (longlong)iVar5 + 0x10) & 0x17;
  *(uint *)((longlong)param_1 + (longlong)iVar5 + 0x10) = uVar8;
  uVar8 = uVar8 & *(uint *)((longlong)param_1 + (longlong)iVar5 + 0x14);
  if (uVar8 != 0) {
    if ((uVar8 & 4) == 0) {
      pcVar6 = "ios_base::failbit set";
      if ((uVar8 & 2) == 0) {
        pcVar6 = "ios_base::eofbit set";
      }
    }
    else {
      pcVar6 = "ios_base::badbit set";
    }
    peVar4 = (error_code *)FUN_1400071e4(local_48,1);
    std::ios_base::failure::failure(local_38,pcVar6,peVar4);
                    /* WARNING: Subroutine does not return */
    _CxxThrowException(local_38,(ThrowInfo *)&DAT_14006f448);
  }
  bVar3 = __uncaught_exception();
  if (!bVar3) {
    FUN_140004b20(local_58);
  }
  plVar2 = *(longlong **)((longlong)*(int *)(*local_58 + 4) + 0x48 + (longlong)local_58);
  if (plVar2 != (longlong *)0x0) {
    (**(code **)(*plVar2 + 0x10))();
  }
  return param_1;
}

