// FUN_140006c10 @ 140006c10

void FUN_140006c10(ios_base *param_1,undefined8 param_2,char param_3)

{
  undefined2 uVar1;
  uint uVar2;
  error_code *peVar3;
  char *pcVar4;
  undefined4 local_48 [4];
  failure local_38 [48];
  
  std::ios_base::_Init(param_1);
  *(undefined8 *)(param_1 + 0x50) = 0;
  *(undefined8 *)(param_1 + 0x48) = param_2;
  uVar1 = FUN_140007970((longlong)param_1,0x20);
  *(undefined2 *)(param_1 + 0x58) = uVar1;
  if (*(longlong *)(param_1 + 0x48) == 0) {
    uVar2 = *(uint *)(param_1 + 0x10) & 0x13 | 4;
    *(uint *)(param_1 + 0x10) = uVar2;
    uVar2 = uVar2 & *(uint *)(param_1 + 0x14);
    if (uVar2 != 0) {
      if ((uVar2 & 4) == 0) {
        pcVar4 = "ios_base::failbit set";
        if ((uVar2 & 2) == 0) {
          pcVar4 = "ios_base::eofbit set";
        }
      }
      else {
        pcVar4 = "ios_base::badbit set";
      }
      peVar3 = (error_code *)FUN_1400071e4(local_48,1);
      std::ios_base::failure::failure(local_38,pcVar4,peVar3);
                    /* WARNING: Subroutine does not return */
      _CxxThrowException(local_38,(ThrowInfo *)&DAT_14006f448);
    }
  }
  if (param_3 != '\0') {
    FUN_14002592c((longlong)param_1);
  }
  return;
}

