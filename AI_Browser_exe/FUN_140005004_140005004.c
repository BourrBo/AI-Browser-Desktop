// FUN_140005004 @ 140005004

void FUN_140005004(longlong param_1,uint param_2)

{
  error_code *peVar1;
  uint uVar2;
  char *pcVar3;
  undefined4 local_48 [4];
  failure local_38 [48];
  
  *(uint *)(param_1 + 0x10) = param_2 & 0x17;
  uVar2 = param_2 & 0x17 & *(uint *)(param_1 + 0x14);
  if (uVar2 == 0) {
    return;
  }
  if ((uVar2 & 4) == 0) {
    pcVar3 = "ios_base::failbit set";
    if ((uVar2 & 2) == 0) {
      pcVar3 = "ios_base::eofbit set";
    }
  }
  else {
    pcVar3 = "ios_base::badbit set";
  }
  peVar1 = (error_code *)FUN_1400071e4(local_48,1);
  std::ios_base::failure::failure(local_38,pcVar3,peVar1);
                    /* WARNING: Subroutine does not return */
  _CxxThrowException(local_38,(ThrowInfo *)&DAT_14006f448);
}

