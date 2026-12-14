// _Init @ 140004770

/* Library Function - Single Match
    protected: void __cdecl std::ios_base::_Init(void) __ptr64
   
   Library: Visual Studio 2019 Release */

void __thiscall std::ios_base::_Init(ios_base *this)

{
  longlong lVar1;
  _Locimp *p_Var2;
  
  *(undefined8 *)(this + 0x40) = 0;
  *(undefined8 *)(this + 8) = 0;
  *(undefined4 *)(this + 0x14) = 0;
  *(undefined4 *)(this + 0x18) = 0x201;
  *(undefined8 *)(this + 0x20) = 6;
  *(undefined8 *)(this + 0x28) = 0;
  *(undefined8 *)(this + 0x30) = 0;
  *(undefined8 *)(this + 0x38) = 0;
  FUN_140005004((longlong)this,0);
  lVar1 = FUN_140026798(0x10);
  if (lVar1 == 0) {
    lVar1 = 0;
  }
  else {
    p_Var2 = FUN_140025070('\x01');
    *(_Locimp **)(lVar1 + 8) = p_Var2;
  }
  *(longlong *)(this + 0x40) = lVar1;
  return;
}

