// _controlfp_s @ 140050bb8

/* Library Function - Single Match
    _controlfp_s
   
   Libraries: Visual Studio 2017 Release, Visual Studio 2019 Release */

errno_t __cdecl _controlfp_s(uint *_CurrentState,uint _NewValue,uint _Mask)

{
  errno_t eVar1;
  ulong *puVar2;
  uint uVar3;
  
  uVar3 = _Mask & 0xfff7ffff;
  if ((_NewValue & uVar3 & 0xfcf0fce0) == 0) {
    if (_CurrentState == (uint *)0x0) {
      thunk_FUN_140051744(_NewValue,uVar3);
    }
    else {
      uVar3 = thunk_FUN_140051744(_NewValue,uVar3);
      *_CurrentState = uVar3;
    }
    eVar1 = 0;
  }
  else {
    if (_CurrentState != (uint *)0x0) {
      uVar3 = thunk_FUN_140051744(0,0);
      *_CurrentState = uVar3;
    }
    puVar2 = __doserrno();
    eVar1 = 0x16;
    *puVar2 = 0x16;
    FUN_14002d030();
  }
  return eVar1;
}

