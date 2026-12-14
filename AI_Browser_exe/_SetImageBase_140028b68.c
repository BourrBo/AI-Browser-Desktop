// _SetImageBase @ 140028b68

/* Library Function - Single Match
    _SetImageBase
   
   Library: Visual Studio 2019 Release */

void _SetImageBase(undefined8 param_1)

{
  longlong lVar1;
  
  lVar1 = FUN_1400294bc();
  *(undefined8 *)(lVar1 + 0x60) = param_1;
  return;
}

