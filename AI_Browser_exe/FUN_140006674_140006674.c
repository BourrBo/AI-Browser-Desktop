// FUN_140006674 @ 140006674

longlong * FUN_140006674(longlong *param_1)

{
  longlong *plVar1;
  bool bVar2;
  int iVar3;
  error_code *peVar4;
  uint uVar5;
  char *pcVar6;
  longlong *local_58;
  char local_50;
  undefined4 local_48 [4];
  failure local_38 [48];
  
  plVar1 = *(longlong **)((longlong)*(int *)(*param_1 + 4) + 0x48 + (longlong)param_1);
  if (plVar1 != (longlong *)0x0) {
    FUN_1400036b0(&local_58,param_1);
    if (local_50 != '\0') {
      iVar3 = (**(code **)(*plVar1 + 0x68))(plVar1);
      uVar5 = 0;
      if (iVar3 == -1) {
        uVar5 = 4;
      }
      iVar3 = *(int *)(*param_1 + 4);
      uVar5 = ~-(uint)(*(longlong *)((longlong)param_1 + (longlong)iVar3 + 0x48) != 0) & 4 |
              uVar5 | *(uint *)((longlong)param_1 + (longlong)iVar3 + 0x10) & 0x17;
      *(uint *)((longlong)param_1 + (longlong)iVar3 + 0x10) = uVar5;
      uVar5 = uVar5 & *(uint *)((longlong)param_1 + (longlong)iVar3 + 0x14);
      if (uVar5 != 0) {
        if ((uVar5 & 4) == 0) {
          pcVar6 = "ios_base::failbit set";
          if ((uVar5 & 2) == 0) {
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
    }
    bVar2 = __uncaught_exception();
    if (!bVar2) {
      FUN_140004b20(local_58);
    }
    plVar1 = *(longlong **)((longlong)*(int *)(*local_58 + 4) + 0x48 + (longlong)local_58);
    if (plVar1 != (longlong *)0x0) {
      (**(code **)(*plVar1 + 0x10))();
    }
  }
  return param_1;
}

