// FUN_14000ec6c @ 14000ec6c

ulonglong FUN_14000ec6c(basic_filebuf<char,std::char_traits<char>_> *param_1)

{
  longlong lVar1;
  undefined8 uVar2;
  bool bVar3;
  ulonglong uVar4;
  ulonglong uVar5;
  
  if (*(longlong *)(param_1 + 0x80) != 0) {
    if ((basic_filebuf<char,std::char_traits<char>_> *)**(longlong **)(param_1 + 0x18) ==
        param_1 + 0x70) {
      lVar1 = *(longlong *)(param_1 + 0x88);
      uVar2 = *(undefined8 *)(param_1 + 0x90);
      **(longlong **)(param_1 + 0x18) = lVar1;
      **(longlong **)(param_1 + 0x38) = lVar1;
      **(int **)(param_1 + 0x50) = (int)uVar2 - (int)lVar1;
    }
    bVar3 = FUN_14000a850((longlong *)param_1);
    uVar5 = -(ulonglong)bVar3 & (ulonglong)param_1;
    uVar4 = FUN_140033bb8(*(FILE **)(param_1 + 0x80));
    if ((int)uVar4 == 0) goto LAB_14000ecd4;
  }
  uVar5 = 0;
LAB_14000ecd4:
  std::basic_filebuf<char,std::char_traits<char>_>::_Init(param_1,(_iobuf *)0x0,2);
  return uVar5;
}

