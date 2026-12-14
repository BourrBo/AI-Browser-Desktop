// FUN_1400095b4 @ 1400095b4

longlong * FUN_1400095b4(longlong *param_1,wchar_t *param_2,uint param_3,int param_4,int param_5)

{
  int iVar1;
  basic_filebuf<char,std::char_traits<char>_> *pbVar2;
  error_code *peVar3;
  uint uVar4;
  char *pcVar5;
  basic_filebuf<char,std::char_traits<char>_> *local_58 [2];
  failure local_48 [48];
  
  if (param_5 != 0) {
    *param_1 = (longlong)&DAT_140055fe8;
    param_1[0x17] = 0;
    param_1[0x1c] = 0;
    param_1[0x1d] = 0;
    param_1[0x1e] = 0;
    param_1[0x16] = (longlong)std::basic_ios<char,std::char_traits<char>_>::vftable;
  }
  *(undefined ***)((longlong)*(int *)(*param_1 + 4) + (longlong)param_1) =
       std::basic_istream<char,std::char_traits<char>_>::vftable;
  *(int *)((longlong)*(int *)(*param_1 + 4) + -4 + (longlong)param_1) =
       *(int *)(*param_1 + 4) + -0x18;
  param_1[1] = 0;
  pbVar2 = (basic_filebuf<char,std::char_traits<char>_> *)(param_1 + 2);
  FUN_1400110a4((ios_base *)((longlong)*(int *)(*param_1 + 4) + (longlong)param_1),pbVar2,'\0');
  *(undefined ***)((longlong)*(int *)(*param_1 + 4) + (longlong)param_1) =
       std::basic_ifstream<char,std::char_traits<char>_>::vftable;
  *(int *)((longlong)*(int *)(*param_1 + 4) + -4 + (longlong)param_1) =
       *(int *)(*param_1 + 4) + -0xb0;
  local_58[0] = pbVar2;
  basic_streambuf<>((undefined8 *)pbVar2);
  *(undefined ***)pbVar2 = std::basic_filebuf<char,std::char_traits<char>_>::vftable;
  std::basic_filebuf<char,std::char_traits<char>_>::_Init(pbVar2,(_iobuf *)0x0,0);
  pbVar2 = FUN_140011c28(pbVar2,param_2,param_3 | 1,param_4);
  if (pbVar2 == (basic_filebuf<char,std::char_traits<char>_> *)0x0) {
    iVar1 = *(int *)(*param_1 + 4);
    uVar4 = ((-(uint)(*(longlong *)((longlong)param_1 + (longlong)iVar1 + 0x48) != 0) & 0xfffffffc)
             + 6 | *(uint *)((longlong)param_1 + (longlong)iVar1 + 0x10)) & 0x17;
    *(uint *)((longlong)param_1 + (longlong)iVar1 + 0x10) = uVar4;
    uVar4 = uVar4 & *(uint *)((longlong)param_1 + (longlong)iVar1 + 0x14);
    if (uVar4 != 0) {
      if ((uVar4 & 4) == 0) {
        pcVar5 = "ios_base::failbit set";
        if ((uVar4 & 2) == 0) {
          pcVar5 = "ios_base::eofbit set";
        }
      }
      else {
        pcVar5 = "ios_base::badbit set";
      }
      peVar3 = (error_code *)FUN_1400071e4((undefined4 *)local_58,1);
      std::ios_base::failure::failure(local_48,pcVar5,peVar3);
                    /* WARNING: Subroutine does not return */
      _CxxThrowException(local_48,(ThrowInfo *)&DAT_14006f448);
    }
  }
  return param_1;
}

