// FUN_140009b00 @ 140009b00

void FUN_140009b00(basic_filebuf<char,std::char_traits<char>_> *param_1)

{
  undefined8 uVar1;
  longlong lVar2;
  LPVOID pvVar3;
  undefined8 *puVar4;
  
  *(undefined ***)param_1 = std::basic_filebuf<char,std::char_traits<char>_>::vftable;
  if ((*(longlong *)(param_1 + 0x80) != 0) &&
     ((basic_filebuf<char,std::char_traits<char>_> *)**(longlong **)(param_1 + 0x18) ==
      param_1 + 0x70)) {
    uVar1 = *(undefined8 *)(param_1 + 0x90);
    lVar2 = *(longlong *)(param_1 + 0x88);
    **(longlong **)(param_1 + 0x18) = lVar2;
    **(longlong **)(param_1 + 0x38) = lVar2;
    **(int **)(param_1 + 0x50) = (int)uVar1 - (int)lVar2;
  }
  if (param_1[0x7c] != (basic_filebuf<char,std::char_traits<char>_>)0x0) {
    FUN_14000ec6c(param_1);
  }
  *(undefined ***)param_1 = std::basic_streambuf<char,std::char_traits<char>_>::vftable;
  pvVar3 = *(LPVOID *)(param_1 + 0x60);
  if (pvVar3 != (LPVOID)0x0) {
    if (*(longlong **)((longlong)pvVar3 + 8) != (longlong *)0x0) {
      puVar4 = (undefined8 *)(**(code **)(**(longlong **)((longlong)pvVar3 + 8) + 0x10))();
      if (puVar4 != (undefined8 *)0x0) {
        (**(code **)*puVar4)(puVar4,1);
      }
    }
    thunk_FUN_14002d0c8(pvVar3);
  }
  return;
}

